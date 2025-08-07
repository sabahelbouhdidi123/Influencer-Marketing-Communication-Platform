import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { UserProfile } from '../models/userProfile';

@Injectable({
  providedIn: 'root'
})
export class UserProfileService {

  private apiUrl = 'http://localhost:8081/userProfile';

  constructor(private http: HttpClient) { }

  getAllUserProfiles(token: string): Observable<UserProfile[]> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.get<UserProfile[]>(`${this.apiUrl}/allUserProfiles`, { headers });
  }

  getUserProfileById(id: number, token: string): Observable<UserProfile> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.get<UserProfile>(`${this.apiUrl}/showUserProfile/${id}`, { headers });
  }

  addUserProfile(UserProfile: UserProfile): Observable<any> {
    return this.http.post(`${this.apiUrl}/addUserProfile`, UserProfile);
  }

  addUserProfiles(UserProfiles: UserProfile[], token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.post(`${this.apiUrl}/addUserProfiles`, UserProfiles, { headers });
  }

  updateUserProfile(id: number, UserProfile: UserProfile, token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.put(`${this.apiUrl}/updateUserProfile/${id}`, UserProfile, { headers });
  }

  deleteUserProfile(id: number, token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.delete(`${this.apiUrl}/deleteUserProfile/${id}`, { headers });
  }


}
