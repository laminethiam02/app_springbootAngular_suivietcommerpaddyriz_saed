import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {ZoneService} from "../../../services/zone.service";
import { Zone } from "../../../models/zone.model"; // Import manquant ajouté

@Component({
    selector: 'app-zone-edit',
    templateUrl: './zone-edit.component.html',
    styleUrls: ['./zone-edit.component.css']
})
export class ZoneEditComponent implements OnInit {
    zoneForm: FormGroup;
    loading = false;
    error = '';
    zoneId!: number;

    constructor(
        private fb: FormBuilder,
        private zoneService: ZoneService,
        private route: ActivatedRoute,
        private router: Router
    ) {
        this.zoneForm = this.fb.group({
            code: ['', [Validators.required, Validators.minLength(2)]],
            nom: ['', [Validators.required]],
            superficieTotale: ['', [Validators.required, Validators.min(0)]]
        });
    }

    ngOnInit(): void {
        this.zoneId = +this.route.snapshot.paramMap.get('id')!;
        this.loadZone();
    }

    loadZone(): void {
        this.loading = true;
        this.zoneService.getZoneById(this.zoneId).subscribe({
            next: (zone) => {
                this.zoneForm.patchValue(zone);
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement de la zone';
                this.loading = false;
            }
        });
    }

    onSubmit(): void {
        if (this.zoneForm.valid) {
            this.loading = true;
            const zone: Zone = { ...this.zoneForm.value, id: this.zoneId };

            this.zoneService.updateZone(this.zoneId, zone).subscribe({
                next: () => {
                    this.router.navigate(['/zones']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la modification de la zone';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/zones']);
    }
}
