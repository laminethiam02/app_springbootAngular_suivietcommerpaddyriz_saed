import { Component, OnInit } from '@angular/core';
import {ZoneService} from "../../services/zone.service";
import {ProducteurService} from "../../services/producteur.service";
import {RizerieService} from "../../services/rizerie.service";
import {UDAService} from "../../services/uda.service";
import {PaddyService} from "../../services/paddy.service";
import {TransformationService} from "../../services/transformation.service";
import {RizBlancService} from "../../services/rizblanc.service";
import {CommercialisationService} from "../../services/commercialisation.service";


@Component({
    selector: 'app-dashboard',
    templateUrl: './dashboard.component.html',
    styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {
    stats = {
        zones: 0,
        producteurs: 0,
        rizeries: 0,
        udas: 0,
        paddies: 0,
        transformations: 0,
        rizBlanc: 0,
        commercialisations: 0,
        totalVentes: 0
    };

    loading = false;
    error = '';

    constructor(
        private zoneService: ZoneService,
        private producteurService: ProducteurService,
        private rizerieService: RizerieService,
        private udaService: UDAService,
        private paddyService: PaddyService,
        private transformationService: TransformationService,
        private rizBlancService: RizBlancService,
        private commercialisationService: CommercialisationService
    ) {}

    ngOnInit(): void {
        this.loadStats();
    }

    loadStats(): void {
        this.loading = true;

        // Zones
        this.zoneService.getAllZones().subscribe(zones => {
            this.stats.zones = zones.length;
        });

        // Producteurs
        this.producteurService.getAllProducteurs().subscribe(producteurs => {
            this.stats.producteurs = producteurs.length;
        });

        // Rizeries
        this.rizerieService.getAllRizeries().subscribe(rizeries => {
            this.stats.rizeries = rizeries.length;
        });

        // UDAs
        this.udaService.getAllUDAs().subscribe(udas => {
            this.stats.udas = udas.length;
        });

        // Paddies
        this.paddyService.getAllPaddies().subscribe(paddies => {
            this.stats.paddies = paddies.length;
            this.loading = false;
        });

        // Transformations
        this.transformationService.getAllTransformations().subscribe(transformations => {
            this.stats.transformations = transformations.length;
        });

        // Riz blanc
        this.rizBlancService.getAllRizBlanc().subscribe(rizBlanc => {
            this.stats.rizBlanc = rizBlanc.length;
        });

        // Commercialisations
        this.commercialisationService.getAllCommercialisations().subscribe(commercialisations => {
            this.stats.commercialisations = commercialisations.length;

            // Calcul du total des ventes
            this.stats.totalVentes = commercialisations.reduce((total, com) => {
                return total + (com.quantiteVendue * com.prixVente);
            }, 0);
        });
    }
}
