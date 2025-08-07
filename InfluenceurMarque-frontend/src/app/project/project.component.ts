import { CommonModule } from '@angular/common';
import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { Project } from '../models/Project';
import { LoginService } from '../services/login.service';
import { ProjectServiceService } from '../services/project-service.service';
import { MatDialog } from '@angular/material/dialog';
import { AddProjectComponent } from './add-project/add-project.component';
import { EditProjectComponent } from './edit-project/edit-project.component';
import { DeleteProjectComponent } from './delete-project/delete-project.component';
import { ViewContractsComponent } from './view-contracts/view-contracts.component';

@Component({
  selector: 'app-project',
  standalone: true,
  imports: [CommonModule,  FormsModule , MatButtonModule],
  templateUrl: './project.component.html',
  styleUrl: './project.component.css'
})
export class ProjectComponent {

  user: any;
  token: any;
  loading = true;
  searchTerm: string = '';

  projects: Project[]=[];

  menuOpen = false;

  title = 'angular-dialog';
  readonly dialog = inject(MatDialog);

  constructor(
    private loginService: LoginService,
    private projectService:ProjectServiceService
  ) {}

  onAddProject():void{
    this.dialog.open(AddProjectComponent,
      {
        width: '80%',  
      }
    );
  }

  onEditProject(project: Project):void{
  
    this.dialog.open(EditProjectComponent,
      {
        width: '70%',  
        data: project
      }
    );
  }


  onDeleteProject(project: Project):void{
  
    this.dialog.open(DeleteProjectComponent,
      {
        width: '70%',  
        data: project
      }
    );
  }

  onViewContractsProject(project: Project):void{
  
    this.dialog.open(ViewContractsComponent,
      {
        width: '2000px',  
        height:'500px',
        data: project
      }
    );
  }

  ngOnInit(): void {
    this.token = this.loginService.getToken();

    this.loginService.getCurrentUser(this.token).subscribe({
      next: (userData) => {
        this.user = userData;
        this.loadProjects();

    
      },
      error: (err) => {
        this.loading = false;
      }
    });
  }

   
loadProjects(): void {
  if (!this.user) return;

  this.projectService.getProjectsForUser(this.user.id, this.token).subscribe({
    next: (data) => {
      this.projects = data.sort((a, b) => {
        const toDate = (arr: number[] | undefined) =>
          arr && arr.length === 6 ? new Date(arr[0], arr[1] - 1, arr[2], arr[3], arr[4], arr[5]) : new Date(0);
      
        const dateA = toDate(a.created_at);
        const dateB = toDate(b.created_at);
      
        return dateB.getTime() - dateA.getTime(); 
      });
    },
    error: (error) => {
      console.error('Error loading contracts:', error);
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

filteredProjects(): Project[] {
  if (!this.searchTerm) {
    return this.projects;
  }

  const term = this.searchTerm.toLowerCase();

  return this.projects.filter(project =>
    project.name.toLowerCase().includes(term) ||
    project.description?.toLowerCase().includes(term)
  );
}

}
