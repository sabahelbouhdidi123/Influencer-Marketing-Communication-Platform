import { AfterViewInit, Component, ElementRef, ViewChild } from '@angular/core';
import {MatButtonModule} from '@angular/material/button';
import {MatIconModule} from '@angular/material/icon';
import {MatFormFieldModule} from '@angular/material/form-field';
import {MatInputModule} from '@angular/material/input';
import {MatDialogModule, MatDialogRef} from '@angular/material/dialog';
import { LoginService } from '../services/login.service';
import { Router } from '@angular/router';
import { FormBuilder, FormGroup, FormsModule, ReactiveFormsModule, Validators } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule,ReactiveFormsModule, FormsModule,MatButtonModule,MatIconModule,MatFormFieldModule,MatInputModule,MatDialogModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css',
  
})
export class LoginComponent implements AfterViewInit{
  @ViewChild('container') containerRef!: ElementRef<HTMLDivElement>;
  @ViewChild('signUpButton') signUpBtnRef!: ElementRef<HTMLButtonElement>;
  @ViewChild('signInButton') signInBtnRef!: ElementRef<HTMLButtonElement>;

  email: string = '';
  password: string = '';  


  errorMessage: any | null = null;
  successMessage: any | null = null;


  signupForm: FormGroup;
  selectedImage: File | null = null;
  imagePreview: string | ArrayBuffer | null = null;

  constructor(private loginService: LoginService,
    private router :Router, private fb: FormBuilder,
    private ref: MatDialogRef<LoginComponent>) { 
    this.signupForm = this.fb.group({
      name: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      userType: ['INFLUENCER', Validators.required]
    });
  }

  ngAfterViewInit(): void {
    this.signUpBtnRef.nativeElement.addEventListener('click', () => {
      this.containerRef.nativeElement.classList.add('right-panel-active');
    });

    this.signInBtnRef.nativeElement.addEventListener('click', () => {
      this.containerRef.nativeElement.classList.remove('right-panel-active');
    });
  }

  
  handleLogin() {
    if (this.email && this.password) {
      this.loginService.login(this.email, this.password).subscribe(
        response => {
          this.errorMessage = ''; 
          this.ref.close('Closed using function');
          this.router.navigateByUrl('/userSpace');

        },
        error => {
          if (error.error && error.error.message) {
            this.errorMessage = error.error.message;
          } else if (typeof error === 'string') {
            this.errorMessage = error;
          } else {
            this.errorMessage = '❌ Login failed. Please try again.';
          }
          this.successMessage = ''; 
            setTimeout(() => {
            this.errorMessage = '';
          }, 5000);
        }
      );
    } else {
      this.errorMessage = '⚠️ Please enter both email and password.';
      this.successMessage = '';
      setTimeout(() => {
        this.errorMessage = '';
      }, 3000);
    }
  }
  

  
  isAdmin(): boolean {
    
    return this.loginService.hasAuthority('ROLE_ADMIN');
  }
  
  isInfluencer(): boolean {
    return this.loginService.hasAuthority('ROLE_INFLUENCER');
  }
  
  isPartner(): boolean {
    return this.loginService.hasAuthority('ROLE_PARTNER');
  }



  

  onImageSelected(event: any): void {
    const file = event.target.files[0];
    if (file) {
      this.selectedImage = file;

      const reader = new FileReader();
      reader.onload = () => {
        this.imagePreview = reader.result;
      };
      reader.readAsDataURL(file);
    }
  }

  onSubmit(): void {
    if (this.signupForm.invalid) {
      this.signupForm.markAllAsTouched();
      return;
    }
  
    const formData = this.signupForm.value;
  
    this.loginService.signup(formData).subscribe({
      next: (response) => {
        this.errorMessage = null;
  
        this.successMessage = typeof response === 'string'
          ? JSON.parse(response).message
          : response || '✅ Registration successful.';

          this.signupForm.reset({
            userType: 'INFLUENCER'
          });
          
          this.selectedImage = null;
          this.imagePreview = null;
  
        this.router.navigateByUrl("/");
      },
      error: (error) => {
        this.successMessage = null;
  
        try {
          const parsed = typeof error.error === 'string'
            ? JSON.parse(error.error)
            : error.error;
  
          this.errorMessage = parsed.error || '❌ An error occurred.';
          this.signupForm.reset({
            userType: 'INFLUENCER'
          });
        } catch (e) {
          this.errorMessage = '❌ Unexpected error format from server.';
        }
      }
    });
  }

  
}
