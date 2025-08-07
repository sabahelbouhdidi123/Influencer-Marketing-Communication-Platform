import { Component, inject } from '@angular/core';
import { LoginService } from '../services/login.service';
import { UserProfileService } from '../services/user-profile.service';
import { ContractService } from '../services/contract.service';
import { Contract } from '../models/contract';
import { CommonModule } from '@angular/common';
import { ProjectServiceService } from '../services/project-service.service';
import { FormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatDialog } from '@angular/material/dialog';
import { AddContractComponent } from './add-contract/add-contract.component';
import { EditContractComponent } from './edit-contract/edit-contract.component';

@Component({
  selector: 'app-contracts',
  standalone: true,
  imports: [CommonModule,  FormsModule , MatButtonModule],
  templateUrl: './contracts.component.html',
  styleUrl: './contracts.component.css'
})
export class ContractsComponent {

  user: any;
  token: any;
  loading = true;
  searchTerm: string = '';

  projectNames: { [id: number]: string } = {};
  userInfos: { [id: number]: { name: string, email: string, type: string, profilePicture:string } } = {};

  contracts: Contract[] = [];

  menuOpen = false;

  title = 'angular-dialog';
  readonly dialog = inject(MatDialog);


  constructor(
    private loginService: LoginService,
    private userProfileService: UserProfileService,
    private contractService: ContractService,
    private projectService:ProjectServiceService
  ) {}

  onAddContract():void{
    this.dialog.open(AddContractComponent,
      {
        width: '80%',  
      }
    );
  }


  
  onEditContract(contract:Contract):void{
    if(contract.status==="IN_PROGRESS" && this.user.userType==="INFLUENCER"){
    this.dialog.open(EditContractComponent,
      {
        width: '70%',  
        data: contract
      }
    );
  }}
 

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
      this.contracts = data.sort((a, b) => {
        const toDate = (arr: number[] | undefined) =>
          arr && arr.length === 6 ? new Date(arr[0], arr[1] - 1, arr[2], arr[3], arr[4], arr[5]) : new Date(0);
      
        const dateA = toDate(a.created_at);
        const dateB = toDate(b.created_at);
      
        return dateB.getTime() - dateA.getTime(); 
      });
      
      this.loadUserInfos();
      this.loadProjectNames();
    },
    error: (error) => {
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


getOtherUserInfo(contract: Contract): { name: string, email: string, type: string , profilePicture:string} {
  const otherUserId = (contract.partnerId === this.user.id) ? contract.influencerId : contract.partnerId;
  return this.userInfos[otherUserId] || { name: 'Chargement...', email: '', type: '', profilePicture:'' };
}
loadUserInfos() {
  this.contracts.forEach(contract => {
    const otherUserId = (contract.partnerId === this.user.id) ? contract.influencerId : contract.partnerId;

    if (!this.userInfos[otherUserId]) {
      this.userProfileService.getUserProfileById(otherUserId, this.token).subscribe(
        (userData) => {
          this.userInfos[otherUserId] = {
            name: userData.name,
            email: userData.email,
            type: userData.userType ?? '',
            profilePicture:userData.profilePicture ??''

          };
        },
        (error) => {
          this.userInfos[otherUserId] = {
            name: '',
            email: '',
            type: '',
            profilePicture:''
          };
        }
      );
    }
  });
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

get filteredContracts(): Contract[] {
  if (!this.searchTerm) {
    return this.contracts;
  }

  const term = this.searchTerm.toLowerCase();

  return this.contracts.filter(contract => {
    const userInfo = this.getOtherUserInfo(contract);
    const projectName = this.getProjectName(contract.projectId).toLowerCase();

    return (
      userInfo.name.toLowerCase().includes(term) ||
      userInfo.type.toLowerCase().includes(term) ||
      userInfo.email.toLowerCase().includes(term) ||
      projectName.includes(term) ||
      contract.status.toLowerCase().includes(term)
    );
  });
}


}
