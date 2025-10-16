import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import {UDA} from "../../../models/uda.model";
import {UDAService} from "../../../services/uda.service";


@Component({
    selector: 'app-uda-list',
    templateUrl: './uda-list.component.html',
    styleUrls: ['./uda-list.component.css']
})
export class UDAListComponent implements OnInit {
    udas: UDA[] = [];
    loading = false;
    error = '';
    searchTerm = '';

    constructor(
        private udaService: UDAService,
        private router: Router
    ) {}

    ngOnInit(): void {
        this.loadUDAs();
    }

    loadUDAs(): void {
        this.loading = true;
        this.udaService.getAllUDAs().subscribe({
            next: (udas) => {
                this.udas = udas;
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement des UDAs';
                this.loading = false;
            }
        });
    }

    onSearch(): void {
        if (this.searchTerm.trim()) {
            this.loading = true;
            this.udaService.searchUDAs(this.searchTerm).subscribe({
                next: (udas) => {
                    this.udas = udas;
                    this.loading = false;
                },
                error: (error) => {
                    this.error = 'Erreur lors de la recherche';
                    this.loading = false;
                }
            });
        } else {
            this.loadUDAs();
        }
    }

    onEdit(id: number): void {
        this.router.navigate(['/udas/edit', id]);
    }

    onDelete(id: number): void {
        if (confirm('Êtes-vous sûr de vouloir supprimer cette UDA ?')) {
            this.udaService.deleteUDA(id).subscribe({
                next: () => {
                    this.udas = this.udas.filter(uda => uda.id !== id);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la suppression de l\'UDA';
                }
            });
        }
    }

    onAdd(): void {
        this.router.navigate(['/udas/add']);
    }
}
