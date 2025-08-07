import { CommonModule } from '@angular/common';
import { Component, HostListener } from '@angular/core';
import { HomeComponent } from "../home/home.component";
import { LoginService } from '../services/login.service';
import { Router } from '@angular/router';
import { DaschboardComponent } from '../daschboard/daschboard.component';
import { MessagesComponent } from '../messages/messages.component';
import { PartnersComponent } from '../partners/partners.component';
import { ContractsComponent } from '../contracts/contracts.component';
import { ProjectComponent } from '../project/project.component';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [CommonModule, HomeComponent, DaschboardComponent, MessagesComponent,
    PartnersComponent, ContractsComponent, ProjectComponent
  ],
  templateUrl: './navbar.component.html',
  styleUrl: './navbar.component.css'
})
export class NavbarComponent {

  collapsed = false;
  userMenuOpen = false;
  activeMenu = '';

  user:any;

  selectedRecipient: any = null;


  constructor( public loginService:LoginService, private router: Router){}

  ngOnInit(): void {

    const token = this.loginService.getToken();
 
    if (!token) {
      this.router.navigate(['/']);
      return;
    }

   this.loginService.getCurrentUser(token).subscribe(
      (userData) => {
        this.user = userData;
        if(this.user.userType==="ADMIN"){
          this.activeMenu = 'dashboard';
        }else{
          this.activeMenu = 'home';
        }
      },
      (Error) => {
        this.router.navigate(['/']);
      });
}

handleSendMessage(recipient: any) {
  this.selectedRecipient = recipient;
  this.setActive('messages');
}
handleLogout(){
  this.loginService.logout();
}


toCapitalized(word: string): string {
  if (!word) return '';
  return word.charAt(0).toUpperCase() + word.slice(1).toLowerCase();
}

  toggleSidebar() {
    this.collapsed = !this.collapsed;
  }

  toggleUserMenu(event: Event) {
    event.stopPropagation();
    this.userMenuOpen = !this.userMenuOpen;
  }

  setActive(menu: string) {
    this.activeMenu = menu;
  }

  @HostListener('document:click')
  onDocumentClick() {
    this.userMenuOpen = false;
  }
}
