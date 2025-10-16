import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import {Rizerie} from "../../../models/rizerie.model";
import {RizerieService} from "../../../services/rizerie.service";

@Component({
    selector: 'app-rizerie-list',
    templateUrl: './rizerie-list.component.html',
    styleUrls: ['./rizerie-list.component.css']
})
export class RizerieListComponent implements OnInit {
    rizeries: Rizerie[] = [];
    loading = false;
    error = '';
    searchTerm = '';

    constructor(
        private rizerieService: RizerieService,
        private router: Router
    ) {}

    ngOnInit(): void {
        this.loadRizeries();
    }

    loadRizeries(): void {
        this.loading = true;
        this.rizerieService.getAllRizeries().subscribe({
            next: (rizeries) => {
                this.rizeries = rizeries;
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement des rizeries';
                this.loading = false;
            }
        });
    }

    onSearch(): void {
        if (this.searchTerm.trim()) {
            this.loading = true;
            this.rizerieService.searchRizeries(this.searchTerm).subscribe({
                next: (rizeries) => {
                    this.rizeries = rizeries;
                    this.loading = false;
                },
                error: (error) => {
                    this.error = 'Erreur lors de la recherche';
                    this.loading = false;
                }
            });
        } else {
            this.loadRizeries();
        }
    }

    onEdit(id: number): void {
        this.router.navigate(['/rizeries/edit', id]);
    }

    onDelete(id: number): void {
        if (confirm('Êtes-vous sûr de vouloir supprimer cette rizerie ?')) {
            this.rizerieService.deleteRizerie(id).subscribe({
                next: () => {
                    this.rizeries = this.rizeries.filter(rizerie => rizerie.id !== id);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la suppression de la rizerie';
                }
            });
        }
    }

    onAdd(): void {
        this.router.navigate(['/rizeries/add']);
    }
}
