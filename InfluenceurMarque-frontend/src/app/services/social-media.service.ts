import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { SocialMedia } from '../models/social-media';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class SocialMediaService {

  private apiUrl = 'http://localhost:8081/socialMedia';

  constructor(private http: HttpClient) { }

  addInfluencer(socialMediaDto: SocialMedia, token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.post(`${this.apiUrl}/addSocialMedia`, socialMediaDto, { headers });
  }
}
