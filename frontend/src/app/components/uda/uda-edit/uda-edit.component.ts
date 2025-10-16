import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {ZoneService} from "../../../services/zone.service";
import {UDAService} from "../../../services/uda.service";
import { Zone } from "../../../models/zone.model";
import {UDA} from "../../../models/uda.model"; // Import manquant ajouté

@Component({
    selector: 'app-uda-edit',
    templateUrl: './uda-edit.component.html',
    styleUrls: ['./uda-edit.component.css']
})
export class UDAEditComponent implements OnInit {
    udaForm: FormGroup;
    zones: Zone[] = [];
    loading = false;
    error = '';
    udaId!: number;

    constructor(
        private fb: FormBuilder,
        private udaService: UDAService,
        private zoneService: ZoneService,
        private route: ActivatedRoute,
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
        this.udaId = +this.route.snapshot.paramMap.get('id')!;
        this.loadZones();
        this.loadUDA();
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

    loadUDA(): void {
        this.loading = true;
        this.udaService.getUDAById(this.udaId).subscribe({
            next: (uda) => {
                this.udaForm.patchValue(uda);
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement de l\'UDA';
                this.loading = false;
            }
        });
    }

    onSubmit(): void {
        if (this.udaForm.valid) {
            this.loading = true;
            const uda: UDA = { ...this.udaForm.value, id: this.udaId };

            this.udaService.updateUDA(this.udaId, uda).subscribe({
                next: () => {
                    this.router.navigate(['/udas']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la modification de l\'UDA';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/udas']);
    }
}
