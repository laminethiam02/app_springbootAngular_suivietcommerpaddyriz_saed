import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import {Paddy} from "../../../models/paddy.model";
import {PaddyService} from "../../../services/paddy.service";


@Component({
    selector: 'app-paddy-list',
    templateUrl: './paddy-list.component.html',
    styleUrls: ['./paddy-list.component.css']
})
export class PaddyListComponent implements OnInit {
    paddies: Paddy[] = [];
    loading = false;
    error = '';
    searchTerm = '';

    constructor(
        private paddyService: PaddyService,
        private router: Router
    ) {}

    ngOnInit(): void {
        this.loadPaddies();
    }

    loadPaddies(): void {
        this.loading = true;
        this.paddyService.getAllPaddies().subscribe({
            next: (paddies) => {
                this.paddies = paddies;
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement des paddies';
                this.loading = false;
            }
        });
    }

    onSearch(): void {
        if (this.searchTerm.trim()) {
            this.loading = true;
            this.paddyService.searchPaddies(this.searchTerm).subscribe({
                next: (paddies) => {
                    this.paddies = paddies;
                    this.loading = false;
                },
                error: (error) => {
                    this.error = 'Erreur lors de la recherche';
                    this.loading = false;
                }
            });
        } else {
            this.loadPaddies();
        }
    }

    onEdit(id: number): void {
        this.router.navigate(['/paddies/edit', id]);
    }

    onDelete(id: number): void {
        if (confirm('Êtes-vous sûr de vouloir supprimer ce paddy ?')) {
            this.paddyService.deletePaddy(id).subscribe({
                next: () => {
                    this.paddies = this.paddies.filter(paddy => paddy.id !== id);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la suppression du paddy';
                }
            });
        }
    }

    onAdd(): void {
        this.router.navigate(['/paddies/add']);
    }
}
