import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {Transformateur} from "../../../models/transformateur.model";
import {Paddy} from "../../../models/paddy.model";
import {TransformationService} from "../../../services/transformation.service";
import {TransformateurService} from "../../../services/transformateur.service";
import {PaddyService} from "../../../services/paddy.service";
import {Transformation} from "../../../models/transformation.model";


@Component({
    selector: 'app-transformation-edit',
    templateUrl: './transformation-edit.component.html',
    styleUrls: ['./transformation-edit.component.css']
})
export class TransformationEditComponent implements OnInit {
    transformationForm: FormGroup;
    transformateurs: Transformateur[] = [];
    paddies: Paddy[] = [];
    loading = false;
    error = '';
    transformationId!: number;

    constructor(
        private fb: FormBuilder,
        private transformationService: TransformationService,
        private transformateurService: TransformateurService,
        private paddyService: PaddyService,
        private route: ActivatedRoute,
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
        this.transformationId = +this.route.snapshot.paramMap.get('id')!;
        this.loadTransformateurs();
        this.loadPaddies();
        this.loadTransformation();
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

    loadTransformation(): void {
        this.loading = true;
        this.transformationService.getTransformationById(this.transformationId).subscribe({
            next: (transformation) => {
                this.transformationForm.patchValue(transformation);
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement de la transformation';
                this.loading = false;
            }
        });
    }

    onSubmit(): void {
        if (this.transformationForm.valid) {
            this.loading = true;
            const transformation: Transformation = { ...this.transformationForm.value, id: this.transformationId };

            this.transformationService.updateTransformation(this.transformationId, transformation).subscribe({
                next: () => {
                    this.router.navigate(['/transformations']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la modification de la transformation';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/transformations']);
    }
}
