import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {ZoneService} from "../../../services/zone.service";
import { Zone } from "../../../models/zone.model"; // Import manquant ajouté

@Component({
    selector: 'app-zone-add',
    templateUrl: './zone-add.component.html',
    styleUrls: ['./zone-add.component.css']
})
export class ZoneAddComponent implements OnInit {
    zoneForm: FormGroup;
    loading = false;
    error = '';

    constructor(
        private fb: FormBuilder,
        private zoneService: ZoneService,
        private router: Router
    ) {
        this.zoneForm = this.fb.group({
            code: ['', [Validators.required, Validators.minLength(2)]],
            nom: ['', [Validators.required]],
            superficieTotale: ['', [Validators.required, Validators.min(0)]]
        });
    }

    ngOnInit(): void {}

    onSubmit(): void {
        if (this.zoneForm.valid) {
            this.loading = true;
            const zone: Zone = this.zoneForm.value;

            this.zoneService.createZone(zone).subscribe({
                next: () => {
                    this.router.navigate(['/zones']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la création de la zone';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/zones']);
    }
}
