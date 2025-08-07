import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatDialogModule, MatDialogRef } from '@angular/material/dialog';
import { ProjectServiceService } from '../../services/project-service.service';
import { LoginService } from '../../services/login.service';
import { InfluencerService } from '../../services/influencer.service';
import { ContractService } from '../../services/contract.service';

@Component({
  selector: 'app-add-contract',
  standalone: true,
  imports: [CommonModule, FormsModule,MatButtonModule,MatIconModule,MatFormFieldModule,MatInputModule,MatDialogModule],
  templateUrl: './add-contract.component.html',
  styleUrl: './add-contract.component.css'
})
export class AddContractComponent {

  @Input() contract: any = {};
  @Input() projects: any[] = [];
  @Input() influencers: any[] = [];
  @Input() partners: any[] = [];

  user:any;
  token:any;

   constructor(private ref: MatDialogRef<AddContractComponent>,
    private projectService:ProjectServiceService,
    private loginService: LoginService,
    private influencerService:InfluencerService,
    private contractService:ContractService
   ){}

   ngOnInit(){

    this.token = this.loginService.getToken();

    this.loginService.getCurrentUser(this.token).subscribe({
      next: (userData) => {
        this.user = userData;
        this.loadProjects();
        this.loadInfluencers();
      },
      error: (err) => {
        console.error('Erreur utilisateur courant', err);
      }
    });



   }

    
loadProjects(): void {
  if (!this.user) return;

  this.projectService.getProjectsForUser(this.user.id, this.token).subscribe({
    next: (data) => {
      this.projects = data;
    },
    error: (error) => {
      console.error('Error loading Projects:', error);
    }
  });
}


    
loadInfluencers(): void {
  if (!this.user) return;

  this.influencerService.getAllInfluencers(this.token).subscribe({
    next: (data) => {
      this.influencers = data;
    },
    error: (error) => {
      console.error('Error loading Influencers:', error);
    }
  });
}

submitContract(): void {
  const payload = {
    projectId: this.contract.project,
    influencerId: this.contract.influencer,
    partnerId: this.user.id, 
    termsAndConditions: this.contract.termsAndConditions,
    status: "IN_PROGRESS"
  };



  this.contractService.addContract(payload, this.token).subscribe({
    next: (response) => {
      alert('Contract created successfully!');
      window.location.reload();
      this.resetForm(); 
    },
    error: (err) => {
      alert('Failed to save contract. Please try again.');
    }
  });
}


resetForm(): void {
  this.contract = {
    project: null,
    influencer: null,
    termsAndConditions: ''
  };
}
}


