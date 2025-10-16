import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import {Transformation} from "../../../models/transformation.model";
import {TransformationService} from "../../../services/transformation.service";


@Component({
    selector: 'app-transformation-list',
    templateUrl: './transformation-list.component.html',
    styleUrls: ['./transformation-list.component.css']
})
export class TransformationListComponent implements OnInit {
    transformations: Transformation[] = [];
    loading = false;
    error = '';
    searchTerm = '';

    constructor(
        private transformationService: TransformationService,
        private router: Router
    ) {}

    ngOnInit(): void {
        this.loadTransformations();
    }

    loadTransformations(): void {
        this.loading = true;
        this.transformationService.getAllTransformations().subscribe({
            next: (transformations) => {
                this.transformations = transformations;
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement des transformations';
                this.loading = false;
            }
        });
    }

    onSearch(): void {
        if (this.searchTerm.trim()) {
            this.loading = true;
            this.transformationService.searchTransformations(this.searchTerm).subscribe({
                next: (transformations) => {
                    this.transformations = transformations;
                    this.loading = false;
                },
                error: (error) => {
                    this.error = 'Erreur lors de la recherche';
                    this.loading = false;
                }
            });
        } else {
            this.loadTransformations();
        }
    }

    onEdit(id: number): void {
        this.router.navigate(['/transformations/edit', id]);
    }

    onDelete(id: number): void {
        if (confirm('Êtes-vous sûr de vouloir supprimer cette transformation ?')) {
            this.transformationService.deleteTransformation(id).subscribe({
                next: () => {
                    this.transformations = this.transformations.filter(transformation => transformation.id !== id);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la suppression de la transformation';
                }
            });
        }
    }

    onAdd(): void {
        this.router.navigate(['/transformations/add']);
    }
}
