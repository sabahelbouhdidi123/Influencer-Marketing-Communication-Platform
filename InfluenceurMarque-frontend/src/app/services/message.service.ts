import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Message } from '../models/message';

@Injectable({
  providedIn: 'root'
})
export class MessageService {

  private apiUrl = 'http://localhost:8081/message';

  constructor(private http: HttpClient) { }

  getAllMessages(token: string): Observable<Message[]> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.get<Message[]>(`${this.apiUrl}/allMessages`, { headers });
  }

  getMessageById(id: number, token: string): Observable<Message> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.get<Message>(`${this.apiUrl}/showMessage/${id}`, { headers });
  }

  addMessage(message: Message, token:any): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.post(`${this.apiUrl}/addMessage`, message, { headers });
  }

  addMessages(messages: Message[], token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.post(`${this.apiUrl}/addMessages`, messages, { headers });
  }

  updateMessage(id:number, message: Message, token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.put(`${this.apiUrl}/updateMessage/${id}`,message, { headers });
  }

  deleteMessage(id: number, token: string): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.delete(`${this.apiUrl}/deleteMessage/${id}`, { headers });
  }


  getMessagesForUser(userId: number, token: string): Observable<Message[]> {
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });
    return this.http.get<Message[]>(`${this.apiUrl}/userMessages/${userId}`, { headers });
  }
}
