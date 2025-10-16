import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {TransformateurService} from "../../../services/transformateur.service";
import {ZoneService} from "../../../services/zone.service";
import {Transformateur} from "../../../models/transformateur.model";
import { Zone } from "../../../models/zone.model"; // Import manquant ajouté

@Component({
    selector: 'app-transformateur-edit',
    templateUrl: './transformateur-edit.component.html',
    styleUrls: ['./transformateur-edit.component.css']
})
export class TransformateurEditComponent implements OnInit {
    transformateurForm: FormGroup;
    zones: Zone[] = [];
    loading = false;
    error = '';
    transformateurId!: number;

    constructor(
        private fb: FormBuilder,
        private transformateurService: TransformateurService,
        private zoneService: ZoneService,
        private route: ActivatedRoute,
        private router: Router
    ) {
        this.transformateurForm = this.fb.group({
            nom: ['', [Validators.required]],
            localisation: ['', [Validators.required]],
            zoneId: ['', [Validators.required]]
        });
    }

    ngOnInit(): void {
        this.transformateurId = +this.route.snapshot.paramMap.get('id')!;
        this.loadZones();
        this.loadTransformateur();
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

    loadTransformateur(): void {
        this.loading = true;
        this.transformateurService.getTransformateurById(this.transformateurId).subscribe({
            next: (transformateur) => {
                this.transformateurForm.patchValue(transformateur);
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement du transformateur';
                this.loading = false;
            }
        });
    }

    onSubmit(): void {
        if (this.transformateurForm.valid) {
            this.loading = true;
            const transformateur: Transformateur = { ...this.transformateurForm.value, id: this.transformateurId };

            this.transformateurService.updateTransformateur(this.transformateurId, transformateur).subscribe({
                next: () => {
                    this.router.navigate(['/transformateurs']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la modification du transformateur';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/transformateurs']);
    }
}
