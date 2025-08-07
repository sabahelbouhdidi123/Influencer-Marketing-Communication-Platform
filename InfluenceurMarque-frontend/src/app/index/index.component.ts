import { CommonModule } from '@angular/common';
import { Component, HostListener, inject } from '@angular/core';
import { MatDialog} from '@angular/material/dialog';
import { LoginComponent } from '../login/login.component';
import { MatButtonModule } from '@angular/material/button';
import { LoginService } from '../services/login.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-index',
  standalone: true,
  imports: [CommonModule , MatButtonModule],
  templateUrl: './index.component.html',
  styleUrl: './index.component.css'
})
export class IndexComponent {

  isScrolled = false;
  menuOpen = false;

  title = 'angular-dialog';
  readonly dialog = inject(MatDialog);
  openLoginDialog():void{
    this.dialog.open(LoginComponent,
      {
        width: '80%',  
      }
    );
  }

  constructor( private loginService:LoginService,private router: Router
  ){} 
  ngOnInit(): void {

    
  }
  @HostListener('window:scroll', [])
  onWindowScroll() {
    this.isScrolled = window.pageYOffset > 50;
  }

  toggleMenu() {
    this.menuOpen = !this.menuOpen;
  }

  closeMenu() {
    this.menuOpen = false;
  }

  activeSection: number = 0; 
  setActiveSection(index: number) {
    this.activeSection = index;
  }

}
