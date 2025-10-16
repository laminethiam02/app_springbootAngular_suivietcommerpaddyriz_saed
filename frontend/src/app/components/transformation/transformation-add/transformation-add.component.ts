import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {Transformateur} from "../../../models/transformateur.model";
import {Paddy} from "../../../models/paddy.model";
import {TransformateurService} from "../../../services/transformateur.service";
import {PaddyService} from "../../../services/paddy.service";
import {TransformationService} from "../../../services/transformation.service";
import {Transformation} from "../../../models/transformation.model";


@Component({
    selector: 'app-transformation-add',
    templateUrl: './transformation-add.component.html',
    styleUrls: ['./transformation-add.component.css']
})
export class TransformationAddComponent implements OnInit {
    transformationForm: FormGroup;
    transformateurs: Transformateur[] = [];
    paddies: Paddy[] = [];
    loading = false;
    error = '';

    constructor(
        private fb: FormBuilder,
        private transformationService: TransformationService,
        private transformateurService: TransformateurService,
        private paddyService: PaddyService,
        private router: Router
    ) {
        this.transformationForm = this.fb.group({
            dateTransformation: ['', [Validators.required]],
            quantitePaddyUtilise: ['', [Validators.required, Validators.min(0)]],
            quantiteRizBlancObtenu: ['', [Validators.required, Validators.min(0)]],
            coefficientTransformation: ['', [Validators.required, Validators.min(0)]],
            rendement: ['', [Validators.required, Validators.min(0)]],
            observations: [''],
            transformateurId: ['', [Validators.required]],
            paddyId: ['', [Validators.required]]
        });
    }

    ngOnInit(): void {
        this.loadTransformateurs();
        this.loadPaddies();
    }

    loadTransformateurs(): void {
        this.transformateurService.getAllTransformateurs().subscribe({
            next: (transformateurs) => {
                this.transformateurs = transformateurs;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement des transformateurs';
            }
        });
    }

    loadPaddies(): void {
        this.paddyService.getAllPaddies().subscribe({
            next: (paddies) => {
                this.paddies = paddies;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement des paddies';
            }
        });
    }

    onSubmit(): void {
        if (this.transformationForm.valid) {
            this.loading = true;
            const transformation: Transformation = this.transformationForm.value;

            this.transformationService.createTransformation(transformation).subscribe({
                next: () => {
                    this.router.navigate(['/transformations']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la création de la transformation';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/transformations']);
    }
}
