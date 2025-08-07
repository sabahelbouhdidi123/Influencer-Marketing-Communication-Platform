import { CommonModule } from '@angular/common';
import { Component, Inject } from '@angular/core';
import { FormBuilder, FormGroup, FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MAT_DIALOG_DATA, MatDialogModule, MatDialogRef } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { Contract } from '../../models/contract';
import { ContractService } from '../../services/contract.service';
import { LoginService } from '../../services/login.service';

@Component({
  selector: 'app-edit-contract',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, FormsModule,MatButtonModule,MatIconModule,MatFormFieldModule,MatInputModule,MatDialogModule],
  templateUrl: './edit-contract.component.html',
  styleUrl: './edit-contract.component.css'
})
export class EditContractComponent {
  form!: FormGroup;
  
  status: string = 'IN_PROCESS';


  constructor( private fb: FormBuilder,private ref: MatDialogRef<EditContractComponent>,
    private contractService: ContractService , private loginService: LoginService,
    @Inject(MAT_DIALOG_DATA) public contract: Contract){
      this.form = this.fb.group({
        status: [this.contract.status || 'IN_PROCESS'] 
      });
    }

  onSave(): void {
    const token = this.loginService.getToken();

    if (!token) {
      return;
    }
  
    this.contract.status = this.status; 

    this.contractService.updateContract(this.contract.id!, this.contract, token)
      .subscribe({
        next: (response) => {
          this.ref.close(this.contract);
        },
        error: (error) => {
        }
      });
  }
  

}
