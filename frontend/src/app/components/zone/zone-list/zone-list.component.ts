import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import {ZoneService} from "../../../services/zone.service";
import { Zone } from "../../../models/zone.model"; // Import manquant ajouté

@Component({
    selector: 'app-zone-list',
    templateUrl: './zone-list.component.html',
    styleUrls: ['./zone-list.component.css']
})
export class ZoneListComponent implements OnInit {
    zones: Zone[] = [];
    loading = false;
    error = '';
    searchTerm = '';

    constructor(
        private zoneService: ZoneService,
        private router: Router
    ) {}

    ngOnInit(): void {
        this.loadZones();
    }

    loadZones(): void {
        this.loading = true;
        this.zoneService.getAllZones().subscribe({
            next: (zones) => {
                this.zones = zones;
                this.loading = false;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement des zones';
                this.loading = false;
            }
        });
    }

    onSearch(): void {
        if (this.searchTerm.trim()) {
            this.loading = true;
            this.zoneService.searchZones(this.searchTerm).subscribe({
                next: (zones) => {
                    this.zones = zones;
                    this.loading = false;
                },
                error: (error) => {
                    this.error = 'Erreur lors de la recherche';
                    this.loading = false;
                }
            });
        } else {
            this.loadZones();
        }
    }

    onEdit(id: number): void {
        this.router.navigate(['/zones/edit', id]);
    }

    onDelete(id: number): void {
        if (confirm('Êtes-vous sûr de vouloir supprimer cette zone ?')) {
            this.zoneService.deleteZone(id).subscribe({
                next: () => {
                    this.zones = this.zones.filter(zone => zone.id !== id);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la suppression de la zone';
                }
            });
        }
    }

    onAdd(): void {
        this.router.navigate(['/zones/add']);
    }
}
