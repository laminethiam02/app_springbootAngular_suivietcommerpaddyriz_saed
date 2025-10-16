import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import {Producteur} from "../../../models/producteur.model";
import {ProducteurService} from "../../../services/producteur.service";

@Component({
    selector: 'app-producteur-list',
    templateUrl: './producteur-list.component.html',
    styleUrls: ['./producteur-list.component.css']
})
export class ProducteurListComponent implements OnInit {
    producteurs: Producteur[] = [];
    loading = false;
    error = '';
    searchTerm = '';

    constructor(
        private producteurService: ProducteurService,
        private router: Router
    ) {}

    ngOnInit(): void {
        this.loadProducteurs();
    }

    loadProducteurs(): void {
        this.loading = true;
        this.producteurService.getAllProducteurs().subscribe({
            next: (producteurs) => {
                this.producteurs = producteurs;
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement des producteurs';
                this.loading = false;
            }
        });
    }

    onSearch(): void {
        if (this.searchTerm.trim()) {
            this.loading = true;
            this.producteurService.searchProducteurs(this.searchTerm).subscribe({
                next: (producteurs) => {
                    this.producteurs = producteurs;
                    this.loading = false;
                },
                error: (error) => {
                    this.error = 'Erreur lors de la recherche';
                    this.loading = false;
                }
            });
        } else {
            this.loadProducteurs();
        }
    }

    onEdit(id: number): void {
        this.router.navigate(['/producteurs/edit', id]);
    }

    onDelete(id: number): void {
        if (confirm('Êtes-vous sûr de vouloir supprimer ce producteur ?')) {
            this.producteurService.deleteProducteur(id).subscribe({
                next: () => {
                    this.producteurs = this.producteurs.filter(producteur => producteur.id !== id);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la suppression du producteur';
                }
            });
        }
    }

    onAdd(): void {
        this.router.navigate(['/producteurs/add']);
    }
}
