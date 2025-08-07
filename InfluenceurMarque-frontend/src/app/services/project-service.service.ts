import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Project } from '../models/Project';

@Injectable({
  providedIn: 'root'
})
export class ProjectServiceService {

  private apiUrl = 'http://localhost:8081/project';

  constructor(private http: HttpClient) { }

  getAllProjects(token: string): Observable<Project[]> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.get<Project[]>(`${this.apiUrl}/allProjects`, { headers });
  }

  getProjectById(id: number, token: string): Observable<Project> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.get<Project>(`${this.apiUrl}/showProject/${id}`, { headers });
  }


  addProject(Project: Project, token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.post(`${this.apiUrl}/addProject`, Project, { headers });
  }

  addProjects(Projects: Project[], token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.post(`${this.apiUrl}/addProjects`, Projects, { headers });
  }

  updateProject(id: number, Project: Project, token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.put(`${this.apiUrl}/updateProject/${id}`,Project, { headers });
  }

  deleteProject(id: number, token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.delete(`${this.apiUrl}/deleteProject/${id}`, { headers });
  }

  getProjectsForUser(userId: number, token: string): Observable<Project[]> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.get<Project[]>(`${this.apiUrl}/partnerProject/${userId}`, { headers });
  }
}
