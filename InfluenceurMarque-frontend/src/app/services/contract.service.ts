import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Contract } from '../models/contract';

@Injectable({
  providedIn: 'root'
})
export class ContractService {

  private apiUrl = 'http://localhost:8081/contract';

  constructor(private http: HttpClient) { }

  getAllContracts(token: string): Observable<Contract[]> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.get<Contract[]>(`${this.apiUrl}/allContracts`, { headers });
  }

  getContractById(id: number, token: string): Observable<Contract> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.get<Contract>(`${this.apiUrl}/showContract/${id}`, { headers });
  }

  addContract(contract: Contract, token:any): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.post(`${this.apiUrl}/addContract`, contract, { headers });
  }

  addContracts(contracts: Contract[], token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.post(`${this.apiUrl}/addContracts`, contracts, { headers });
  }

  updateContract(id:number, contract: Contract, token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.put(`${this.apiUrl}/updateContract/${id}`,contract, { headers });
  }

  deleteContract(id: number, token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.delete(`${this.apiUrl}/deleteContract/${id}`, { headers });
  }


  getContractsForUser(userId: number, token: string): Observable<Contract[]> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.get<Contract[]>(`${this.apiUrl}/userContract/${userId}`, { headers });
  }
}