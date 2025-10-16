import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {Producteur} from "../../../models/producteur.model";
import {PaddyService} from "../../../services/paddy.service";
import {ProducteurService} from "../../../services/producteur.service";
import {Paddy} from "../../../models/paddy.model";


@Component({
    selector: 'app-paddy-edit',
    templateUrl: './paddy-edit.component.html',
    styleUrls: ['./paddy-edit.component.css']
})
export class PaddyEditComponent implements OnInit {
    paddyForm: FormGroup;
    producteurs: Producteur[] = [];
    loading = false;
    error = '';
    paddyId!: number;

    constructor(
        private fb: FormBuilder,
        private paddyService: PaddyService,
        private producteurService: ProducteurService,
        private route: ActivatedRoute,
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
        this.paddyId = +this.route.snapshot.paramMap.get('id')!;
        this.loadProducteurs();
        this.loadPaddy();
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

    loadPaddy(): void {
        this.loading = true;
        this.paddyService.getPaddyById(this.paddyId).subscribe({
            next: (paddy) => {
                this.paddyForm.patchValue(paddy);
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement du paddy';
                this.loading = false;
            }
        });
    }

    onSubmit(): void {
        if (this.paddyForm.valid) {
            this.loading = true;
            const paddy: Paddy = { ...this.paddyForm.value, id: this.paddyId };

            this.paddyService.updatePaddy(this.paddyId, paddy).subscribe({
                next: () => {
                    this.router.navigate(['/paddies']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la modification du paddy';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/paddies']);
    }
}
