import { Component, Inject } from '@angular/core';
import { ProjectServiceService } from '../../services/project-service.service';
import { ActivatedRoute } from '@angular/router';
import { Project } from '../../models/Project';
import { MAT_DIALOG_DATA, MatDialogModule, MatDialogRef } from '@angular/material/dialog';
import { LoginService } from '../../services/login.service';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-edit-project',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, FormsModule,MatButtonModule,MatIconModule,MatFormFieldModule,MatInputModule,MatDialogModule],
  templateUrl: './edit-project.component.html',
  styleUrl: './edit-project.component.css'
})
export class EditProjectComponent {


  name: string = '';
  description: string = '';

  constructor(
    private ref: MatDialogRef<EditProjectComponent>,
    private projectService: ProjectServiceService,
    @Inject(MAT_DIALOG_DATA) public project: Project,
    private loginService: LoginService
  ) {
    this.name = this.project.name;
    this.description = this.project.description;
  }


  updateProject(): void {
    const token = this.loginService.getToken();

    if (!token) {
      return;
    }
  
    this.project.name = this.name;
    this.project.description = this.description;
  
    this.projectService.updateProject(this.project.id!, this.project, token)
      .subscribe({
        next: (response) => {
          this.ref.close(this.project);
        },
        error: (error) => {
          console.error('Erreur lors de la mise à jour du contrat:', error);
        }
      });
  }
  



}
