import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {UDAService} from "../../../services/uda.service";
import {ZoneService} from "../../../services/zone.service";
import {UDA} from "../../../models/uda.model";
import { Zone } from "../../../models/zone.model"; // Import manquant ajouté

@Component({
    selector: 'app-uda-add',
    templateUrl: './uda-add.component.html',
    styleUrls: ['./uda-add.component.css']
})
export class UDAAddComponent implements OnInit {
    udaForm: FormGroup;
    zones: Zone[] = [];
    loading = false;
    error = '';

    constructor(
        private fb: FormBuilder,
        private udaService: UDAService,
        private zoneService: ZoneService,
        private router: Router
    ) {
        this.udaForm = this.fb.group({
            nom: ['', [Validators.required]],
            localisation: ['', [Validators.required]],
            numeroEnregistrement: ['', [Validators.required]],
            nomPresident: ['', [Validators.required]],
            nombreMembres: ['', [Validators.required, Validators.min(1)]],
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
        if (this.udaForm.valid) {
            this.loading = true;
            const uda: UDA = this.udaForm.value;

            this.udaService.createUDA(uda).subscribe({
                next: () => {
                    this.router.navigate(['/udas']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la création de l\'UDA';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/udas']);
    }
}
