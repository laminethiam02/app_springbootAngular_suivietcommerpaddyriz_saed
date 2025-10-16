import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {Transformation} from "../../../models/transformation.model";
import {RizBlancService} from "../../../services/rizblanc.service";
import {TransformationService} from "../../../services/transformation.service";
import {RizBlanc} from "../../../models/rizblanc.model";


@Component({
    selector: 'app-rizblanc-edit',
    templateUrl: './rizblanc-edit.component.html',
    styleUrls: ['./rizblanc-edit.component.css']
})
export class RizblancEditComponent implements OnInit {
    rizBlancForm: FormGroup;
    transformations: Transformation[] = [];
    loading = false;
    error = '';
    rizBlancId!: number;

    constructor(
        private fb: FormBuilder,
        private rizBlancService: RizBlancService,
        private transformationService: TransformationService,
        private route: ActivatedRoute,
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
        this.rizBlancId = +this.route.snapshot.paramMap.get('id')!;
        this.loadTransformations();
        this.loadRizBlanc();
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

    loadRizBlanc(): void {
        this.loading = true;
        this.rizBlancService.getRizBlancById(this.rizBlancId).subscribe({
            next: (rizBlanc) => {
                this.rizBlancForm.patchValue(rizBlanc);
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement du riz blanc';
                this.loading = false;
            }
        });
    }

    onSubmit(): void {
        if (this.rizBlancForm.valid) {
            this.loading = true;
            const rizBlanc: RizBlanc = { ...this.rizBlancForm.value, id: this.rizBlancId };

            this.rizBlancService.updateRizBlanc(this.rizBlancId, rizBlanc).subscribe({
                next: () => {
                    this.router.navigate(['/rizblanc']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la modification du riz blanc';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/rizblanc']);
    }
}
