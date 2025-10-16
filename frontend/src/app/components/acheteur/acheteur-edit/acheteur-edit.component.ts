import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {AcheteurService} from "../../../services/acheteur.service";
import {Acheteur} from "../../../models/acheteur.model";


@Component({
    selector: 'app-acheteur-edit',
    templateUrl: './acheteur-edit.component.html',
    styleUrls: ['./acheteur-edit.component.css']
})
export class AcheteurEditComponent implements OnInit {
    acheteurForm: FormGroup;
    loading = false;
    error = '';
    acheteurId!: number;

    constructor(
        private fb: FormBuilder,
        private acheteurService: AcheteurService,
        private route: ActivatedRoute,
        private router: Router
    ) {
        this.acheteurForm = this.fb.group({
            nom: ['', [Validators.required]],
            type: ['', [Validators.required]],
            contact: ['', [Validators.required]],
            localisation: ['', [Validators.required]]
        });
    }

    ngOnInit(): void {
        this.acheteurId = +this.route.snapshot.paramMap.get('id')!;
        this.loadAcheteur();
    }

    loadAcheteur(): void {
        this.loading = true;
        this.acheteurService.getAcheteurById(this.acheteurId).subscribe({
            next: (acheteur) => {
                this.acheteurForm.patchValue(acheteur);
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement de l\'acheteur';
                this.loading = false;
            }
        });
    }

    onSubmit(): void {
        if (this.acheteurForm.valid) {
            this.loading = true;
            const acheteur: Acheteur = { ...this.acheteurForm.value, id: this.acheteurId };

            this.acheteurService.updateAcheteur(this.acheteurId, acheteur).subscribe({
                next: () => {
                    this.router.navigate(['/acheteurs']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la modification de l\'acheteur';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/acheteurs']);
    }

    getTypeDisplay(type: string): string {
        const types: { [key: string]: string } = {
            'GROSSISTE': 'Grossiste',
            'DETAILANT': 'Détaillant',
            'SUPERMARCHE': 'Supermarché',
            'RESTAURANT': 'Restaurant',
            'PARTICULIER': 'Particulier',
            'EXPORTATEUR': 'Exportateur',
            'DISTRIBUTEUR': 'Distributeur'
        };
        return types[type] || type;
    }
}
