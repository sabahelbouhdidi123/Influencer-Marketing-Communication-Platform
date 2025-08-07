import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Partner } from '../models/partner';

@Injectable({
  providedIn: 'root'
})
export class PartnerService {

  private apiUrl = 'http://localhost:8081/partner';

  constructor(private http: HttpClient) { }

  getAllPartners(token: string): Observable<Partner[]> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.get<Partner[]>(`${this.apiUrl}/allPartners`, { headers });
  }

  getPartnerById(id: number, token: string): Observable<Partner> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.get<Partner>(`${this.apiUrl}/showPartner/${id}`, { headers });
  }

  addPartner(partner: Partner): Observable<any> {
    return this.http.post(`${this.apiUrl}/addPartner`, partner);
  }

  addPartners(partners: Partner[], token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.post(`${this.apiUrl}/addPartners`, partners, { headers });
  }

  updatePartner(id: number, partner: Partner, token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.put(`${this.apiUrl}/updatePartner/${id}`,partner, { headers });
  }

  deletePartner(id: number, token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.delete(`${this.apiUrl}/deletePartner/${id}`, { headers });
  }
}
