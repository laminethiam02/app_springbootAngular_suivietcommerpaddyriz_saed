import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {RizerieService} from "../../../services/rizerie.service";
import {ZoneService} from "../../../services/zone.service";
import {Rizerie} from "../../../models/rizerie.model";
import { Zone } from "../../../models/zone.model"; // Import manquant ajouté

@Component({
    selector: 'app-rizerie-edit',
    templateUrl: './rizerie-edit.component.html',
    styleUrls: ['./rizerie-edit.component.css']
})
export class RizerieEditComponent implements OnInit {
    rizerieForm: FormGroup;
    zones: Zone[] = [];
    loading = false;
    error = '';
    rizerieId!: number;

    constructor(
        private fb: FormBuilder,
        private rizerieService: RizerieService,
        private zoneService: ZoneService,
        private route: ActivatedRoute,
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
        this.rizerieId = +this.route.snapshot.paramMap.get('id')!;
        this.loadZones();
        this.loadRizerie();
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

    loadRizerie(): void {
        this.loading = true;
        this.rizerieService.getRizerieById(this.rizerieId).subscribe({
            next: (rizerie) => {
                this.rizerieForm.patchValue(rizerie);
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement de la rizerie';
                this.loading = false;
            }
        });
    }

    onSubmit(): void {
        if (this.rizerieForm.valid) {
            this.loading = true;
            const rizerie: Rizerie = { ...this.rizerieForm.value, id: this.rizerieId };

            this.rizerieService.updateRizerie(this.rizerieId, rizerie).subscribe({
                next: () => {
                    this.router.navigate(['/rizeries']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la modification de la rizerie';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/rizeries']);
    }
}
