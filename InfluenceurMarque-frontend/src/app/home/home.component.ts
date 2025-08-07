import { Component, ElementRef, EventEmitter, Output, ViewChild } from '@angular/core';
import { LoginService } from '../services/login.service';
import { UserProfileService } from '../services/user-profile.service';
import { CommonModule } from '@angular/common';
import { InfluencerService } from '../services/influencer.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule ],
  templateUrl: './home.component.html',
  styleUrl: './home.component.css'
})
export class HomeComponent {
  user:any;
  profiles: any[] = [];
  filteredProfiles: any[] = [];
  influencersSocials: { [id: number]: any[] } = {};

  @Output() messageRequested = new EventEmitter<any>();

  iconMap: { [key: string]: string } = {
  linkedin: 'fab fa-linkedin',
  github: 'fab fa-github',
  twitter: 'fab fa-twitter',
  facebook: 'fab fa-facebook',
  instagram: 'fab fa-instagram',
};


  @ViewChild('carousel') carousel!: ElementRef<HTMLDivElement>;

  constructor( private loginService:LoginService, private userProfileService : UserProfileService,
    private InfluencerService : InfluencerService, private router: Router
  ){}


  scrollLeft() {
    this.carousel.nativeElement.scrollBy({ left: -(260 + 20) * 3, behavior: 'smooth' });
  }

  scrollRight() {
    this.carousel.nativeElement.scrollBy({ left: (260 + 20) * 3, behavior: 'smooth' });
  }



  ngOnInit(): void {

    const token = this.loginService.getToken();
 
   this.loginService.getCurrentUser(token).subscribe(
      (userData) => {
        this.user = userData;
      },
      (Error) => {
        this.router.navigate(['/']);
      });




      this.userProfileService.getAllUserProfiles(token).subscribe(
        (profiles) => {
    
          const others = profiles.filter(p => p.id !== this.user.id);
    
          if (this.user.userType === 'INFLUENCER') {
            this.filteredProfiles = others.filter(p => p.userType === 'PARTNER');
          } 
          else {
            this.filteredProfiles = others;
          }

          this.filteredProfiles
          .filter(p => p.userType === 'INFLUENCER')
          .forEach(p => this.getInfluencerById(p.id));
        },
        (profilesError) => {
          console.error('An error occurred while fetching profiles!', profilesError);
        }
      );

}


toCapitalized(word: string): string {
  if (!word) return '';
  return word.charAt(0).toUpperCase() + word.slice(1).toLowerCase();
}

getInfluencerById(id: number){

  const token = this.loginService.getToken();

  this.InfluencerService.getInfluencerById(id,token).subscribe(
    (influencer) => {
      this.influencersSocials[id] = influencer.socialMediaDto || [];
    },
    (influencerError) => {
      console.error('An error occurred while fetching influencer!', influencerError);
    }
  );

}


goToMessages(profile: any) {
  this.messageRequested.emit(profile);
}

}
