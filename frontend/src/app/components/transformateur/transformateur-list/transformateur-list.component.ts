import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import {Transformateur} from "../../../models/transformateur.model";
import {TransformateurService} from "../../../services/transformateur.service";


@Component({
    selector: 'app-transformateur-list',
    templateUrl: './transformateur-list.component.html',
    styleUrls: ['./transformateur-list.component.css']
})
export class TransformateurListComponent implements OnInit {
    transformateurs: Transformateur[] = [];
    loading = false;
    error = '';
    searchTerm = '';

    constructor(
        private transformateurService: TransformateurService,
        private router: Router
    ) {}

    ngOnInit(): void {
        this.loadTransformateurs();
    }

    loadTransformateurs(): void {
        this.loading = true;
        this.transformateurService.getAllTransformateurs().subscribe({
            next: (transformateurs) => {
                this.transformateurs = transformateurs;
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement des transformateurs';
                this.loading = false;
            }
        });
    }

    onSearch(): void {
        if (this.searchTerm.trim()) {
            this.loading = true;
            this.transformateurService.searchTransformateurs(this.searchTerm).subscribe({
                next: (transformateurs) => {
                    this.transformateurs = transformateurs;
                    this.loading = false;
                },
                error: (error) => {
                    this.error = 'Erreur lors de la recherche';
                    this.loading = false;
                }
            });
        } else {
            this.loadTransformateurs();
        }
    }

    onEdit(id: number): void {
        this.router.navigate(['/transformateurs/edit', id]);
    }

    onDelete(id: number): void {
        if (confirm('Êtes-vous sûr de vouloir supprimer ce transformateur ?')) {
            this.transformateurService.deleteTransformateur(id).subscribe({
                next: () => {
                    this.transformateurs = this.transformateurs.filter(transformateur => transformateur.id !== id);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la suppression du transformateur';
                }
            });
        }
    }

    onAdd(): void {
        this.router.navigate(['/transformateurs/add']);
    }
}
