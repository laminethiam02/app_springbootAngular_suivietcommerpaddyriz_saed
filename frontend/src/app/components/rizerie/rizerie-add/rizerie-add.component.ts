import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {RizerieService} from "../../../services/rizerie.service";
import {ZoneService} from "../../../services/zone.service";
import {Rizerie} from "../../../models/rizerie.model";
import { Zone } from "../../../models/zone.model"; // Import manquant ajouté

@Component({
    selector: 'app-rizerie-add',
    templateUrl: './rizerie-add.component.html',
    styleUrls: ['./rizerie-add.component.css']
})
export class RizerieAddComponent implements OnInit {
    rizerieForm: FormGroup;
    zones: Zone[] = [];
    loading = false;
    error = '';

    constructor(
        private fb: FormBuilder,
        private rizerieService: RizerieService,
        private zoneService: ZoneService,
        private router: Router
    ) {
        this.rizerieForm = this.fb.group({
            nom: ['', [Validators.required]],
            localisation: ['', [Validators.required]],
            numeroLicence: ['', [Validators.required]],
            capacite: ['', [Validators.required, Validators.min(0)]],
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
        if (this.rizerieForm.valid) {
            this.loading = true;
            const rizerie: Rizerie = this.rizerieForm.value;

            this.rizerieService.createRizerie(rizerie).subscribe({
                next: () => {
                    this.router.navigate(['/rizeries']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la création de la rizerie';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/rizeries']);
    }
}
