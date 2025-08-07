import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Influencer } from '../models/influencer';

@Injectable({
  providedIn: 'root'
})
export class InfluencerService {
  private apiUrl = 'http://localhost:8081/influencer';

  constructor(private http: HttpClient) { }

  getAllInfluencers(token: string): Observable<Influencer[]> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.get<Influencer[]>(`${this.apiUrl}/allInfluencers`, { headers });
  }

  getInfluencerById(id: number, token: string): Observable<Influencer> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.get<Influencer>(`${this.apiUrl}/showInfluencer/${id}`, { headers });
  }

  addInfluencer(influencer: Influencer): Observable<any> {
    return this.http.post(`${this.apiUrl}/addInfluencer`, influencer);
  }

  addInfluencers(influencers: Influencer[], token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.post(`${this.apiUrl}/addInfluencers`, influencers, { headers });
  }

  updateInfluencer(id: number, influencer: Influencer, token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.put(`${this.apiUrl}/updateInfluencer/${id}`, influencer, { headers });
  }

  deleteInfluencer(id: number, token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.delete(`${this.apiUrl}/deleteInfluencer/${id}`, { headers });
  }



}
