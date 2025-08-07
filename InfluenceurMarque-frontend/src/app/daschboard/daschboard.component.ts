import { Component } from '@angular/core';
import { InfluencerService } from '../services/influencer.service';
import { PartnerService } from '../services/partner.service';
import { ProjectServiceService } from '../services/project-service.service';
import { ContractService } from '../services/contract.service';
import { LoginService } from '../services/login.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-daschboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './daschboard.component.html',
  styleUrl: './daschboard.component.css'
})
export class DaschboardComponent {

  totalInfluencers: number = 0;
  totalPartners: number = 0;
  totalProjects: number = 0;
  totalContracts: number = 0;

  token: any;

  constructor(private influencerService: InfluencerService,
    private partnerService: PartnerService,
    private projectService: ProjectServiceService,
    private ContractService: ContractService,
    private loginService : LoginService
  ) {}

  ngOnInit(): void {
    this.token = this.loginService.getToken();
    if (this.token) {
      this.loadStatistics();
    } else {
      console.warn("Token not found. Please log in.");
    }
  }

  loadStatistics(): void {
    this.influencerService.getAllInfluencers(this.token!).subscribe({
      next: (data) => {
        this.totalInfluencers = data.length;
      },
      error: (error) => {
        console.error('Failed to load influencers:', error);
      }
    });

    this.partnerService.getAllPartners(this.token!).subscribe({
      next: (data) => {
        this.totalPartners = data.length;
      },
      error: (error) => {
        console.error('Failed to load partners:', error);
      }
    });

    this.projectService.getAllProjects(this.token!).subscribe({
      next: (data) => {
        this.totalProjects = data.length;
      },
      error: (error) => {
        console.error('Failed to load projects:', error);
      }
    });

    this.ContractService.getAllContracts(this.token!).subscribe({
      next: (data) => {
        this.totalContracts = data.length;
      },
      error: (error) => {
        console.error('Failed to load contracts:', error);
      }
    });
  }
}