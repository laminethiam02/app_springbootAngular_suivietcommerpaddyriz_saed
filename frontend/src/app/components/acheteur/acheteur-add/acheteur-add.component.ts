import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {AcheteurService} from "../../../services/acheteur.service";
import {Acheteur} from "../../../models/acheteur.model";


@Component({
    selector: 'app-acheteur-add',
    templateUrl: './acheteur-add.component.html',
    styleUrls: ['./acheteur-add.component.css']
})
export class AcheteurAddComponent implements OnInit {
    acheteurForm: FormGroup;
    loading = false;
    error = '';

    constructor(
        private fb: FormBuilder,
        private acheteurService: AcheteurService,
        private router: Router
    ) {
        this.acheteurForm = this.fb.group({
            nom: ['', [Validators.required]],
            type: ['', [Validators.required]],
            contact: ['', [Validators.required]],
            localisation: ['', [Validators.required]]
        });
    }

    ngOnInit(): void {}

    onSubmit(): void {
        if (this.acheteurForm.valid) {
            this.loading = true;
            const acheteur: Acheteur = this.acheteurForm.value;

            this.acheteurService.createAcheteur(acheteur).subscribe({
                next: () => {
                    this.router.navigate(['/acheteurs']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la création de l\'acheteur';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/acheteurs']);
    }
}
