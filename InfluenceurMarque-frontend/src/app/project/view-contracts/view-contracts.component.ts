import { CommonModule } from '@angular/common';
import { Component, Inject } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MAT_DIALOG_DATA, MatDialogModule, MatDialogRef } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { Project } from '../../models/Project';
import { LoginService } from '../../services/login.service';
import { UserProfileService } from '../../services/user-profile.service';
import { Contract } from '../../models/contract';

@Component({
  selector: 'app-view-contracts',
  standalone: true,
  imports: [CommonModule, 
    ReactiveFormsModule, 
    FormsModule,
    MatButtonModule,
    MatIconModule,
    MatFormFieldModule,
    MatInputModule,
    MatDialogModule],
  templateUrl: './view-contracts.component.html',
  styleUrl: './view-contracts.component.css'
})
export class ViewContractsComponent {
  contracts: Contract[] = [];
  userInfos: { [id: number]: { name: string, email: string, type: string, profilePicture:string } } = {};

  token:any;
  user:any;
  searchTerm: string = '';

  constructor(
    private ref: MatDialogRef<ViewContractsComponent>,
    @Inject(MAT_DIALOG_DATA) public project: Project,
    private loginService: LoginService,
    private userProfileService: UserProfileService
  ) {
    this.token = this.loginService.getToken();
    this.loginService.getCurrentUser(this.token).subscribe({
      next: (userData) => {
        this.user = userData;
        this.loadContracts();
        this.loadUserInfos();
      },
      error: (err) => {
        console.error('Erreur utilisateur courant', err);
      }
    });
  }

  
  loadContracts(): void {
  
    if (!this.project.contractsDto) {
      this.contracts = [];
      return;
    }
  
     this.contracts = this.project.contractsDto.sort((a, b) => {
          const toDate = (arr: number[] | undefined) =>
            arr && arr.length === 6 ? new Date(arr[0], arr[1] - 1, arr[2], arr[3], arr[4], arr[5]) : new Date(0);
        
          const dateA = toDate(a.created_at);
          const dateB = toDate(b.created_at);
        
          return dateB.getTime() - dateA.getTime(); 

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

  get filteredContracts(): Contract[] {
    if (!this.searchTerm) {
      return this.contracts;
    }
  
    const term = this.searchTerm.toLowerCase();
  
    return this.contracts.filter(contract => {
      const userInfo = this.getOtherUserInfo(contract);
      const projectName = this.project.name.toLowerCase();
  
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
