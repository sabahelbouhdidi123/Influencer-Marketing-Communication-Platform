import { Component } from '@angular/core';
import { LoginService } from '../services/login.service';
import { UserProfileService } from '../services/user-profile.service';
import { ContractService } from '../services/contract.service';
import { Contract } from '../models/contract';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ProjectServiceService } from '../services/project-service.service';

@Component({
  selector: 'app-partners',
  standalone: true,
  imports: [CommonModule,  FormsModule],
  templateUrl: './partners.component.html',
  styleUrl: './partners.component.css'
})
export class PartnersComponent {

  user: any;
  token: any;
  loading = true;

  contracts: Contract[] = [];
  partnerProfiles: any[] = [];
  searchTerm: string = '';

  selectedProfile: any = null;
  selectedContracts: Contract[] = [];

  projectNames: { [id: number]: string } = {};


  constructor(
    private loginService: LoginService,
    private userProfileService: UserProfileService,
    private contractService: ContractService,
    private projectService:ProjectServiceService
  ) {}

  ngOnInit(): void {
    this.token = this.loginService.getToken();

    this.loginService.getCurrentUser(this.token).subscribe({
      next: (userData) => {
        this.user = userData;
        this.loadContracts();

    
      },
      error: (err) => {
        this.loading = false;
      }
    });
  }


  
  loadContracts(): void {
    if (!this.user) return;
  
    this.contractService.getContractsForUser(this.user.id, this.token).subscribe({
      next: (data) => {
        this.contracts = data.filter(c => c.status === 'SIGNED');
  
        this.loadProjectNames();

        const profileIds = new Set<number>();
  
        this.contracts.forEach(contract => {
          if (contract.influencerId !== this.user.id) {
            profileIds.add(contract.influencerId);
          } else if (contract.partnerId !== this.user.id) {
            profileIds.add(contract.partnerId);
          }
        });
  
        const profileRequests = Array.from(profileIds).map(id =>
          this.userProfileService.getUserProfileById(id, this.token)
        );
  
        Promise.all(profileRequests.map(req => req.toPromise()))
          .then((profiles: any[]) => {
            this.partnerProfiles = profiles;
            this.loading = false;
          })
          .catch((error) => {
            this.loading = false;
          });
      },
      error: (error) => {
        this.loading = false;
      }
    });
  }
  
  filteredProfiles(): any[] {
    if (!this.searchTerm.trim()) return this.partnerProfiles;
  
    const term = this.searchTerm.toLowerCase();
    return this.partnerProfiles.filter(profile =>
      profile.name?.toLowerCase().includes(term) ||
      profile.email?.toLowerCase().includes(term) ||
      profile.description?.toLowerCase().includes(term)
    );
  }
  


  onPartnerClick(profile: any): void {
    if (this.selectedProfile && this.selectedProfile.id === profile.id) {
      this.selectedProfile = null;
      this.selectedContracts = [];
      return;
    }
  
    this.selectedProfile = profile;
  
    this.selectedContracts = this.contracts.filter(contract =>
      (contract.influencerId === profile.id || contract.partnerId === profile.id)
    );
  }
  
getProjectName(projectId: number): string {
  return this.projectNames[projectId] || 'Chargement...';
}
  
loadProjectNames() {
  this.contracts.forEach(contract => {
    const projectId = contract.projectId;
    if (!this.projectNames[projectId]) {
      this.projectService.getProjectById(projectId, this.token).subscribe(
        (project) => {
          this.projectNames[projectId] = project.name;
        },
        (error) => {
          this.projectNames[projectId] = 'Erreur';
        }
      );
    }
  });
}

formatDateArray(dateArray: any): string {
  if (!dateArray) return '';
  if (!dateArray || dateArray.length < 6) return '';
  const [year, month, day, hour, minute, second] = dateArray;
  const date = new Date(year, month - 1, day, hour, minute, second);

  return date.toLocaleString('en-En', {
    day: '2-digit',
    month: '2-digit',
    year: 'numeric',
    hour: '2-digit',
    minute: '2-digit',
  });
}
  
}
