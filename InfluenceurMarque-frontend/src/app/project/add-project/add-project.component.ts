import { Component, Input } from '@angular/core';
import { Project } from '../../models/Project';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatDialogModule, MatDialogRef } from '@angular/material/dialog';
import { ProjectServiceService } from '../../services/project-service.service';
import { LoginService } from '../../services/login.service';

@Component({
  selector: 'app-add-project',
  standalone: true,
  imports: [CommonModule, FormsModule,MatButtonModule,MatIconModule,MatFormFieldModule,MatInputModule,MatDialogModule],
  templateUrl: './add-project.component.html',
  styleUrl: './add-project.component.css'
})
export class AddProjectComponent {

  @Input() project: any = {};

  user:any;
  token:any;

  constructor(private ref: MatDialogRef<AddProjectComponent>,
    private projectService:ProjectServiceService,
    private loginService: LoginService
   ){}

   ngOnInit(){

    this.token = this.loginService.getToken();

    this.loginService.getCurrentUser(this.token).subscribe({
      next: (userData) => {
        this.user = userData;
      },
      error: (err) => {
        console.error('Erreur utilisateur courant', err);
      }
    });
  }

  submitProject(): void {
    const payload = {
      name: this.project.name,
      description: this.project.description,
      partnerDto: this.user,
      contractDtos: []
    };
  
  
  
    this.projectService.addProject(payload, this.token).subscribe({
      next: (response) => {
        alert('Contract project successfully!');
        window.location.reload();
        this.resetForm(); 
      },
      error: (err) => {
        alert('Failed to save contract. Please try again.');
      }
    });
  }

  
resetForm(): void {
  this.project = {
    name: '',
    description:''
  };
}
}