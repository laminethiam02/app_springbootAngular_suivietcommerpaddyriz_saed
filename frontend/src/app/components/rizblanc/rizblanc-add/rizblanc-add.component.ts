import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {Transformation} from "../../../models/transformation.model";
import {RizBlancService} from "../../../services/rizblanc.service";
import {TransformationService} from "../../../services/transformation.service";
import {RizBlanc} from "../../../models/rizblanc.model";


@Component({
    selector: 'app-rizblanc-add',
    templateUrl: './rizblanc-add.component.html',
    styleUrls: ['./rizblanc-add.component.css']
})
export class RizblancAddComponent implements OnInit {
    rizBlancForm: FormGroup;
    transformations: Transformation[] = [];
    loading = false;
    error = '';

    constructor(
        private fb: FormBuilder,
        private rizBlancService: RizBlancService,
        private transformationService: TransformationService,
        private router: Router
    ) {
        this.rizBlancForm = this.fb.group({
            quantite: ['', [Validators.required, Validators.min(0)]],
            prixAchat: ['', [Validators.required, Validators.min(0)]],
            dateTransformation: ['', [Validators.required]],
            qualite: ['', [Validators.required]],
            tauxBrisure: ['', [Validators.required, Validators.min(0), Validators.max(100)]],
            transformationId: ['', [Validators.required]]
        });
    }

    ngOnInit(): void {
        this.loadTransformations();
    }

    loadTransformations(): void {
        this.transformationService.getAllTransformations().subscribe({
            next: (transformations) => {
                this.transformations = transformations;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement des transformations';
            }
        });
    }

    onSubmit(): void {
        if (this.rizBlancForm.valid) {
            this.loading = true;
            const rizBlanc: RizBlanc = this.rizBlancForm.value;

            this.rizBlancService.createRizBlanc(rizBlanc).subscribe({
                next: () => {
                    this.router.navigate(['/rizblanc']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la création du riz blanc';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/rizblanc']);
    }
}
