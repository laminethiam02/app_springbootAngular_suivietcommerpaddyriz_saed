import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ProducteurService } from "../../../services/producteur.service";
import { ZoneService } from "../../../services/zone.service";
import { Producteur } from "../../../models/producteur.model";
import { Zone } from "../../../models/zone.model"; // Import manquant ajouté

@Component({
    selector: 'app-producteur-add',
    templateUrl: './producteur-add.component.html',
    styleUrls: ['./producteur-add.component.css']
})
export class ProducteurAddComponent implements OnInit {
    producteurForm: FormGroup;
    zones: Zone[] = [];
    loading = false;
    error = '';

    constructor(
        private fb: FormBuilder,
        private producteurService: ProducteurService,
        private zoneService: ZoneService,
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
        this.loadZones();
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

    onSubmit(): void {
        if (this.producteurForm.valid) {
            this.loading = true;
            const producteur: Producteur = this.producteurForm.value;

            this.producteurService.createProducteur(producteur).subscribe({
                next: () => {
                    this.router.navigate(['/producteurs']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la création du producteur';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/producteurs']);
    }
}
