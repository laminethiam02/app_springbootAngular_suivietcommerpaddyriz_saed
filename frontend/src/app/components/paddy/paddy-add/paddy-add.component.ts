import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {Producteur} from "../../../models/producteur.model";
import {PaddyService} from "../../../services/paddy.service";
import {ProducteurService} from "../../../services/producteur.service";
import {Paddy} from "../../../models/paddy.model";


@Component({
    selector: 'app-paddy-add',
    templateUrl: './paddy-add.component.html',
    styleUrls: ['./paddy-add.component.css']
})
export class PaddyAddComponent implements OnInit {
    paddyForm: FormGroup;
    producteurs: Producteur[] = [];
    loading = false;
    error = '';

    constructor(
        private fb: FormBuilder,
        private paddyService: PaddyService,
        private producteurService: ProducteurService,
        private router: Router
    ) {
        this.paddyForm = this.fb.group({
            quantite: ['', [Validators.required, Validators.min(0)]],
            prixAchat: ['', [Validators.required, Validators.min(0)]],
            dateProduction: ['', [Validators.required]],
            qualite: ['', [Validators.required]],
            humidite: ['', [Validators.required, Validators.min(0), Validators.max(100)]],
            producteurId: ['', [Validators.required]]
        });
    }

    ngOnInit(): void {
        this.loadProducteurs();
    }

    loadProducteurs(): void {
        this.producteurService.getAllProducteurs().subscribe({
            next: (producteurs) => {
                this.producteurs = producteurs;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement des producteurs';
            }
        });
    }

    onSubmit(): void {
        if (this.paddyForm.valid) {
            this.loading = true;
            const paddy: Paddy = this.paddyForm.value;

            this.paddyService.createPaddy(paddy).subscribe({
                next: () => {
                    this.router.navigate(['/paddies']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la création du paddy';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/paddies']);
    }
}
