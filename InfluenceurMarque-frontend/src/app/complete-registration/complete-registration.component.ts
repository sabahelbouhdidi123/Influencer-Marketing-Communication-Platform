import { Component, Inject, PLATFORM_ID } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule, ReactiveFormsModule, NgForm } from '@angular/forms';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { LoginService } from '../services/login.service';
import { HttpClient } from '@angular/common/http';
import { timeout, catchError, of } from 'rxjs';
import { InfluencerService } from '../services/influencer.service';
import { Influencer } from '../models/influencer';
import { PartnerService } from '../services/partner.service';
import { Partner } from '../models/partner';

@Component({
  selector: 'app-complete-registration',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, FormsModule, RouterModule],
  templateUrl: './complete-registration.component.html',
  styleUrls: ['./complete-registration.component.css'],
})
export class CompleteRegistrationComponent {
  userEmail = '';
  userType = '';
  userName = '';
  profileImage = '';

  successMessage: string = '';

  password: string = '';
  confirmPassword: string = '';
  description: string = '';

  isTokenValid: boolean = false;

  countries: string[] = [];
  allData: { country: string; cities: string[] }[] = [];

  selectedCountry: string = '';
  cities: string[] = [];
  selectedCity: string = '';

  platforms: string[] = ['linkedin', 'github', 'twitter', 'facebook', 'instagram'];
  selectedPlatform: string = '';
  addedPlatforms: string[] = [];
  errorMessage: string = '';

  socialLinks: { [key: string]: string } = {};

  iconMap: { [key: string]: string } = {
    linkedin: 'fab fa-linkedin',
    github: 'fab fa-github',
    twitter: 'fab fa-twitter',
    facebook: 'fab fa-facebook',
    instagram: 'fab fa-instagram',
  };

  isBrowser: boolean;

  constructor(
    private http: HttpClient,
    private route: ActivatedRoute,
    private loginService: LoginService,
    private influencerService: InfluencerService,
    private partnerService:PartnerService,
    @Inject(PLATFORM_ID) private platformId: Object
  ) {
    this.isBrowser = isPlatformBrowser(this.platformId);
  }

  ngOnInit(): void {
    this.route.queryParams.subscribe(params => {
      const token = params['token'];
      if (token) {
        this.loginService.validateRegistrationToken(token).subscribe({
          next: (response: any) => {
            this.userEmail = response.email;
            this.userName = response.name;
            this.userType = response.userType;
            this.profileImage = response.profileImage;
            this.isTokenValid = true;

            if (this.isBrowser) {
              this.getCountriesWithCities().pipe(
                timeout(5000),
                catchError(err => {
                  return of({ data: [] });
                })
              ).subscribe((res: any) => {
                this.allData = res.data || [];
                this.countries = this.allData.map(item => item.country);
              });
            } else {
              this.allData = [
                { country: 'France', cities: ['Paris', 'Lyon'] },
                { country: 'Maroc', cities: ['Casablanca', 'Rabat'] }
              ];
              this.countries = this.allData.map(item => item.country);
            }
          },
          error: (err) => {
            this.isTokenValid = false;
          }
        });
      } else {
        this.isTokenValid = false;
        
      }
    });
  }

  getCountriesWithCities() {
    return this.http.get<any>('https://countriesnow.space/api/v0.1/countries');
  }

  onCountryChange(): void {
    const found = this.allData.find(item => item.country === this.selectedCountry);
    this.cities = found ? found.cities : [];
    this.selectedCity = '';
  }

  addSocial(): void {
    if (!this.selectedPlatform) return;
    if (this.addedPlatforms.includes(this.selectedPlatform)) {
      this.errorMessage = 'Platform already added!';
      setTimeout(() => (this.errorMessage = ''), 2500);
      return;
    }
    this.addedPlatforms.push(this.selectedPlatform);
    this.socialLinks[this.selectedPlatform] = '';
    this.selectedPlatform = '';
  }

  removeSocial(platform: string): void {
    this.addedPlatforms = this.addedPlatforms.filter((p) => p !== platform);
    delete this.socialLinks[platform];
  }
  
  onSubmit(form: NgForm): void {
    if (this.password !== this.confirmPassword) {
      this.errorMessage = '⚠️ Passwords do not match.';
      setTimeout(() => this.errorMessage = '', 3000);
      return;
    }
  
    if (!form.valid) {
      this.errorMessage = '❌ Please fill out the form correctly.';
      setTimeout(() => this.errorMessage = '', 3000);
      return;
    }
  
    const basePayload = {
      email: this.userEmail,
      password: this.password,
      description: this.description,
      country: this.selectedCountry,
      city: this.selectedCity,
      name: this.userName,
      userType: this.userType,
      sentMessagesDto: [],
      receivedMessagesDto: [],
      contractsDto: [],
    };
  
    let payload: Influencer | Partner;
    if (this.userType === 'INFLUENCER') {
      payload = {
        ...basePayload,
        socialMediaDto: this.addedPlatforms.map(platform => ({
          platform: platform,
          link: this.socialLinks[platform] || ''
        }))
      } as Influencer;
    } else {
      payload = {
        ...basePayload,
        projectsDto: []
      } as Partner;
    }
  
    const serviceCall = this.userType === 'INFLUENCER'
      ? this.influencerService.addInfluencer(payload as Influencer)
      : this.partnerService.addPartner(payload as Partner);
  
    serviceCall.subscribe({
      next: () => {
        this.successMessage = '✅ Registration successful! Go to ';
        form.resetForm();
        this.password = '';
        this.confirmPassword = '';
        this.description = '';
        this.selectedCountry = '';
        this.selectedCity = '';
        this.addedPlatforms = [];
        this.socialLinks = {};
      },
      error: (err) => {
        this.errorMessage = '❌ Registration failed.';
        console.error(err);
        setTimeout(() => this.errorMessage = '', 3000);
      }
    });
  }
  
  
}
