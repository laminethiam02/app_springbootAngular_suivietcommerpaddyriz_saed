import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {ProducteurService} from "../../../services/producteur.service";
import {ZoneService} from "../../../services/zone.service";
import {Producteur} from "../../../models/producteur.model";
import { Zone } from "../../../models/zone.model"; // Import manquant ajouté

@Component({
    selector: 'app-producteur-edit',
    templateUrl: './producteur-edit.component.html',
    styleUrls: ['./producteur-edit.component.css']
})
export class ProducteurEditComponent implements OnInit {
    producteurForm: FormGroup;
    zones: Zone[] = [];
    loading = false;
    error = '';
    producteurId!: number;

    constructor(
        private fb: FormBuilder,
        private producteurService: ProducteurService,
        private zoneService: ZoneService,
        private route: ActivatedRoute,
        private router: Router
    ) {
        this.producteurForm = this.fb.group({
            nom: ['', [Validators.required]],
            prenom: ['', [Validators.required]],
            cin: ['', [Validators.required]],
            localisation: ['', [Validators.required]],
            zoneId: ['', [Validators.required]]
        });
    }

    ngOnInit(): void {
        this.producteurId = +this.route.snapshot.paramMap.get('id')!;
        this.loadZones();
        this.loadProducteur();
    }

    loadZones(): void {
        this.zoneService.getAllZones().subscribe({
            next: (zones) => {
                this.zones = zones;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement des zones';
            }
        });
    }

    loadProducteur(): void {
        this.loading = true;
        this.producteurService.getProducteurById(this.producteurId).subscribe({
            next: (producteur) => {
                this.producteurForm.patchValue(producteur);
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement du producteur';
                this.loading = false;
            }
        });
    }

    onSubmit(): void {
        if (this.producteurForm.valid) {
            this.loading = true;
            const producteur: Producteur = { ...this.producteurForm.value, id: this.producteurId };

            this.producteurService.updateProducteur(this.producteurId, producteur).subscribe({
                next: () => {
                    this.router.navigate(['/producteurs']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la modification du producteur';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/producteurs']);
    }
}
