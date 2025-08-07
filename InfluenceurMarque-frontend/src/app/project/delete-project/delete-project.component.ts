import { CommonModule } from '@angular/common';
import { Component, Inject } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MAT_DIALOG_DATA, MatDialogModule, MatDialogRef } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { LoginService } from '../../services/login.service';
import { Project } from '../../models/Project';
import { ProjectServiceService } from '../../services/project-service.service';

@Component({
  selector: 'app-delete-project',
  standalone: true,
  imports: [CommonModule, 
    ReactiveFormsModule, 
    FormsModule,
    MatButtonModule,
    MatIconModule,
    MatFormFieldModule,
    MatInputModule,
    MatDialogModule],

  templateUrl: './delete-project.component.html',
  styleUrl: './delete-project.component.css'
})
export class DeleteProjectComponent {

  constructor(
    private ref: MatDialogRef<DeleteProjectComponent>,
    private projectService: ProjectServiceService,
    @Inject(MAT_DIALOG_DATA) public project: Project,
    private loginService: LoginService
  ) {
    
  }


  deleteProject(): void {
    const token = this.loginService.getToken();

    if (!token) {
      console.error('Token is missing');
      return;
    }
  
   
    this.projectService.deleteProject(this.project.id!, token)
      .subscribe({
        next: (response) => {
          window.location.reload();
          this.ref.close();
        },
        error: (error) => {
          console.error('Erreur lors de la mise à jour du contrat:', error);
        }
      });
  }

}
