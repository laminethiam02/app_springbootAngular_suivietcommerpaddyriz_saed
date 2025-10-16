import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { Acheteur } from "../../../models/acheteur.model";
import { AcheteurService } from "../../../services/acheteur.service";

@Component({
    selector: 'app-acheteur-list',
    templateUrl: './acheteur-list.component.html',
    styleUrls: ['./acheteur-list.component.css']
})
export class AcheteurListComponent implements OnInit {
    acheteurs: Acheteur[] = [];
    filteredAcheteurs: Acheteur[] = [];
    loading = false;
    error = '';
    searchTerm = '';
    currentPage = 1;
    itemsPerPage = 10;
    totalItems = 0;

    // Filtres
    typeFilter = '';
    localisationFilter = '';

    // Types d'acheteurs pour le filtre
    types = [
        { value: '', label: 'Tous les types' },
        { value: 'GROSSISTE', label: 'Grossiste' },
        { value: 'DETAILANT', label: 'Détaillant' },
        { value: 'SUPERMARCHE', label: 'Supermarché' },
        { value: 'RESTAURANT', label: 'Restaurant' },
        { value: 'PARTICULIER', label: 'Particulier' },
        { value: 'EXPORTATEUR', label: 'Exportateur' },
        { value: 'DISTRIBUTEUR', label: 'Distributeur' }
    ];

    constructor(
        private acheteurService: AcheteurService,
        private router: Router
    ) {}

    ngOnInit(): void {
        this.loadAcheteurs();
    }

    loadAcheteurs(): void {
        this.loading = true;
        this.acheteurService.getAllAcheteurs().subscribe({
            next: (acheteurs) => {
                this.acheteurs = acheteurs;
                this.filteredAcheteurs = acheteurs;
                this.totalItems = acheteurs.length;
                this.applyFilters();
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement des acheteurs';
                this.loading = false;
            }
        });
    }

    onSearch(): void {
        this.currentPage = 1;
        this.applyFilters();
    }

    applyFilters(): void {
        let filtered = this.acheteurs;

        // Filtre par recherche textuelle
        if (this.searchTerm.trim()) {
            const term = this.searchTerm.toLowerCase();
            filtered = filtered.filter(acheteur =>
                acheteur.nom.toLowerCase().includes(term) ||
                acheteur.contact.toLowerCase().includes(term) ||
                acheteur.localisation.toLowerCase().includes(term) ||
                acheteur.type.toLowerCase().includes(term)
            );
        }

        // Filtre par type
        if (this.typeFilter) {
            filtered = filtered.filter(acheteur => acheteur.type === this.typeFilter);
        }

        // Filtre par localisation
        if (this.localisationFilter.trim()) {
            const location = this.localisationFilter.toLowerCase();
            filtered = filtered.filter(acheteur =>
                acheteur.localisation.toLowerCase().includes(location)
            );
        }

        this.filteredAcheteurs = filtered;
        this.totalItems = filtered.length;
        this.currentPage = 1;
    }

    clearFilters(): void {
        this.searchTerm = '';
        this.typeFilter = '';
        this.localisationFilter = '';
        this.applyFilters();
    }

    onEdit(id: number): void {
        this.router.navigate(['/acheteurs/edit', id]);
    }

    onDelete(id: number): void {
        if (confirm('Êtes-vous sûr de vouloir supprimer cet acheteur ? Cette action est irréversible.')) {
            this.acheteurService.deleteAcheteur(id).subscribe({
                next: () => {
                    this.acheteurs = this.acheteurs.filter(acheteur => acheteur.id !== id);
                    this.applyFilters();
                },
                error: (error) => {
                    this.error = 'Erreur lors de la suppression de l\'acheteur';
                }
            });
        }
    }

    onAdd(): void {
        this.router.navigate(['/acheteurs/add']);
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

    getTypeBadgeClass(type: string): string {
        const classes: { [key: string]: string } = {
            'GROSSISTE': 'badge-primary',
            'DETAILANT': 'badge-secondary',
            'SUPERMARCHE': 'badge-success',
            'RESTAURANT': 'badge-danger',
            'PARTICULIER': 'badge-warning',
            'EXPORTATEUR': 'badge-info',
            'DISTRIBUTEUR': 'badge-dark'
        };
        return classes[type] || 'badge-light';
    }

    // Pagination
    get paginatedAcheteurs(): Acheteur[] {
        const startIndex = (this.currentPage - 1) * this.itemsPerPage;
        return this.filteredAcheteurs.slice(startIndex, startIndex + this.itemsPerPage);
    }

    get totalPages(): number {
        return Math.ceil(this.totalItems / this.itemsPerPage);
    }

    get pages(): number[] {
        const pages = [];
        for (let i = 1; i <= this.totalPages; i++) {
            pages.push(i);
        }
        return pages;
    }

    goToPage(page: number): void {
        if (page >= 1 && page <= this.totalPages) {
            this.currentPage = page;
        }
    }

    nextPage(): void {
        if (this.currentPage < this.totalPages) {
            this.currentPage++;
        }
    }

    previousPage(): void {
        if (this.currentPage > 1) {
            this.currentPage--;
        }
    }

    hasActiveFilters(): boolean {
        return !!(this.searchTerm || this.typeFilter || this.localisationFilter);
    }

    getInitial(nom: string): string {
        return nom && nom.length > 0 ? nom.charAt(0).toUpperCase() : '';
    }
}
