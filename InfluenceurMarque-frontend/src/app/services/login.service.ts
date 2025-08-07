import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, tap } from 'rxjs/operators';
import {  Router } from '@angular/router';
import { JwtHelperService } from '@auth0/angular-jwt';
import {  HttpParams } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class LoginService {
  private apiUrl = 'http://localhost:8081';
  user:any;

  constructor(private http: HttpClient,private router: Router,private jwtHelper: JwtHelperService) {}


  public login(username: string, password: string): Observable<any> {

    return this.http.post<any>(`${this.apiUrl}/authenticate`, { mail: username, password }, { responseType: 'text' as 'json' }).pipe(
      tap(response => {
        localStorage.setItem('authUser', response);
      }),
      catchError(error => {
        return throwError(error);
      })
    );
  }

  public logout(): void {
    localStorage.removeItem('authUser');
    localStorage.removeItem('user');
    this.router.navigateByUrl('/');
  }

  public isAuthenticated(): boolean {
    return !!localStorage.getItem('authUser');
  }

  getDecodedToken() {
    const token = localStorage.getItem('authUser') as string;
    return this.jwtHelper.decodeToken(token);
  }

  getToken(){
    return localStorage.getItem('authUser') as string;
  }

  hasAuthority(authority: string): boolean {
    const decodedToken = this.getDecodedToken();
    if (decodedToken && decodedToken.authorities) {
      return decodedToken.authorities.some((auth: { authority: string }) => auth.authority === authority);
    }
    return false;
  }

  reloadCurrentRoute() {

    this.router.routeReuseStrategy.shouldReuseRoute = () => false;

    this.router.onSameUrlNavigation = 'reload';

    this.router.navigate([this.router.url]);

  }

  signup(formData: any) {
    return this.http.post(`${this.apiUrl}/register`, formData, { responseType: 'text' });

  }


  getCurrentUser(token: string) {
    const decodedToken = this.getDecodedToken();
    const userName = decodedToken.sub;

    console.log(userName);
    const headers = new HttpHeaders({
      'Authorization': 'Bearer ' + token
    });

    const params = new HttpParams().set('mail', userName);

    const options = {
      headers: headers,
      params: params,
      withCredentials: true
    };

    return this.http.get(`${this.apiUrl}/showCurrentUser`, options);
  }


  validateRegistrationToken(token: string): Observable<any> {
    return this.http.post(`${this.apiUrl}/validateRegistrationToken`, { token });
  }

}
