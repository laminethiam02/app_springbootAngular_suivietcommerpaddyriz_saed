import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import {RizBlanc} from "../../../models/rizblanc.model";
import {RizBlancService} from "../../../services/rizblanc.service";


@Component({
    selector: 'app-rizblanc-list',
    templateUrl: './rizblanc-list.component.html',
    styleUrls: ['./rizblanc-list.component.css']
})
export class RizblancListComponent implements OnInit {
    rizBlancs: RizBlanc[] = [];
    loading = false;
    error = '';
    searchTerm = '';

    constructor(
        private rizBlancService: RizBlancService,
        private router: Router
    ) {}

    ngOnInit(): void {
        this.loadRizBlancs();
    }

    loadRizBlancs(): void {
        this.loading = true;
        this.rizBlancService.getAllRizBlanc().subscribe({
            next: (rizBlancs) => {
                this.rizBlancs = rizBlancs;
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement du riz blanc';
                this.loading = false;
            }
        });
    }

    onSearch(): void {
        if (this.searchTerm.trim()) {
            this.loading = true;
            this.rizBlancService.searchRizBlanc(this.searchTerm).subscribe({
                next: (rizBlancs) => {
                    this.rizBlancs = rizBlancs;
                    this.loading = false;
                },
                error: (error) => {
                    this.error = 'Erreur lors de la recherche';
                    this.loading = false;
                }
            });
        } else {
            this.loadRizBlancs();
        }
    }

    onEdit(id: number): void {
        this.router.navigate(['/rizblanc/edit', id]);
    }

    onDelete(id: number): void {
        if (confirm('Êtes-vous sûr de vouloir supprimer ce riz blanc ?')) {
            this.rizBlancService.deleteRizBlanc(id).subscribe({
                next: () => {
                    this.rizBlancs = this.rizBlancs.filter(rizBlanc => rizBlanc.id !== id);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la suppression du riz blanc';
                }
            });
        }
    }

    onAdd(): void {
        this.router.navigate(['/rizblanc/add']);
    }
}
