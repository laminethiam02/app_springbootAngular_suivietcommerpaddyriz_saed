import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {TransformateurService} from "../../../services/transformateur.service";
import {ZoneService} from "../../../services/zone.service";
import {Transformateur} from "../../../models/transformateur.model";
import { Zone } from "../../../models/zone.model"; // Import manquant ajouté

@Component({
    selector: 'app-transformateur-add',
    templateUrl: './transformateur-add.component.html',
    styleUrls: ['./transformateur-add.component.css']
})
export class TransformateurAddComponent implements OnInit {
    transformateurForm: FormGroup;
    zones: Zone[] = [];
    loading = false;
    error = '';

    constructor(
        private fb: FormBuilder,
        private transformateurService: TransformateurService,
        private zoneService: ZoneService,
        private router: Router
    ) {
        this.transformateurForm = this.fb.group({
            nom: ['', [Validators.required]],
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
        if (this.transformateurForm.valid) {
            this.loading = true;
            const transformateur: Transformateur = this.transformateurForm.value;

            this.transformateurService.createTransformateur(transformateur).subscribe({
                next: () => {
                    this.router.navigate(['/transformateurs']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la création du transformateur';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/transformateurs']);
    }
}
