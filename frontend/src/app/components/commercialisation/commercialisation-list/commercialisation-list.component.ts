import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { Commercialisation } from "../../../models/commercialisation.model";
import { CommercialisationService } from "../../../services/commercialisation.service";

@Component({
    selector: 'app-commercialisation-list',
    templateUrl: './commercialisation-list.component.html',
    styleUrls: ['./commercialisation-list.component.css']
})
export class CommercialisationListComponent implements OnInit {
    commercialisations: Commercialisation[] = [];
    loading = false;
    error = '';
    searchTerm = '';

    constructor(
        private commercialisationService: CommercialisationService,
        private router: Router
    ) {}

    ngOnInit(): void {
        this.loadCommercialisations();
    }

    loadCommercialisations(): void {
        this.loading = true;
        this.commercialisationService.getAllCommercialisations().subscribe({
            next: (commercialisations) => {
                this.commercialisations = commercialisations;
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement des commercialisations';
                this.loading = false;
            }
        });
    }

    onSearch(): void {
        if (this.searchTerm.trim()) {
            this.loading = true;
            this.commercialisationService.searchCommercialisations(this.searchTerm).subscribe({
                next: (commercialisations) => {
                    this.commercialisations = commercialisations;
                    this.loading = false;
                },
                error: (error) => {
                    this.error = 'Erreur lors de la recherche';
                    this.loading = false;
                }
            });
        } else {
            this.loadCommercialisations();
        }
    }

    onEdit(id: number): void {
        this.router.navigate(['/commercialisations/edit', id]);
    }

    onDelete(id: number): void {
        if (confirm('Êtes-vous sûr de vouloir supprimer cette commercialisation ?')) {
            this.commercialisationService.deleteCommercialisation(id).subscribe({
                next: () => {
                    this.commercialisations = this.commercialisations.filter(commercialisation => commercialisation.id !== id);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la suppression de la commercialisation';
                }
            });
        }
    }

    onAdd(): void {
        this.router.navigate(['/commercialisations/add']);
    }

    // Méthode manquante ajoutée
    getStatusBadgeClass(statut: string): string {
        const statusClasses: { [key: string]: string } = {
            'EN_ATTENTE': 'badge badge-warning',
            'CONFIRME': 'badge badge-success',
            'ANNULE': 'badge badge-danger',
            'LIVRE': 'badge badge-info',
            'PAYE': 'badge badge-primary',
            'EN_COURS': 'badge badge-secondary'
        };
        return statusClasses[statut] || 'badge badge-light';
    }

    // Optionnel: Méthode pour afficher un libellé plus lisible pour les statuts
    getStatusDisplay(statut: string): string {
        const statusLabels: { [key: string]: string } = {
            'EN_ATTENTE': 'En attente',
            'CONFIRME': 'Confirmé',
            'ANNULE': 'Annulé',
            'LIVRE': 'Livré',
            'PAYE': 'Payé',
            'EN_COURS': 'En cours'
        };
        return statusLabels[statut] || statut;
    }
}
