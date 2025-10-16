import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import {Acheteur} from "../../../models/acheteur.model";
import {Paddy} from "../../../models/paddy.model";
import {RizBlanc} from "../../../models/rizblanc.model";
import {CommercialisationService} from "../../../services/commercialisation.service";
import {AcheteurService} from "../../../services/acheteur.service";
import {PaddyService} from "../../../services/paddy.service";
import {RizBlancService} from "../../../services/rizblanc.service";
import {Commercialisation} from "../../../models/commercialisation.model";


@Component({
    selector: 'app-commercialisation-add',
    templateUrl: './commercialisation-add.component.html',
    styleUrls: ['./commercialisation-add.component.css']
})
export class CommercialisationAddComponent implements OnInit {
    commercialisationForm: FormGroup;
    acheteurs: Acheteur[] = [];
    paddies: Paddy[] = [];
    rizBlancs: RizBlanc[] = [];
    loading = false;
    error = '';

    constructor(
        private fb: FormBuilder,
        private commercialisationService: CommercialisationService,
        private acheteurService: AcheteurService,
        private paddyService: PaddyService,
        private rizBlancService: RizBlancService,
        private router: Router
    ) {
        this.commercialisationForm = this.fb.group({
            dateVente: ['', [Validators.required]],
            quantiteVendue: ['', [Validators.required, Validators.min(0)]],
            prixVente: ['', [Validators.required, Validators.min(0)]],
            modePaiement: ['', [Validators.required]],
            statut: ['', [Validators.required]],
            acheteurId: ['', [Validators.required]],
            paddyId: [''],
            rizBlancId: ['']
        });
    }

    ngOnInit(): void {
        this.loadAcheteurs();
        this.loadPaddies();
        this.loadRizBlancs();
    }

    loadAcheteurs(): void {
        this.acheteurService.getAllAcheteurs().subscribe({
            next: (acheteurs) => {
                this.acheteurs = acheteurs;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement des acheteurs';
            }
        });
    }

    loadPaddies(): void {
        this.paddyService.getAllPaddies().subscribe({
            next: (paddies) => {
                this.paddies = paddies;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement des paddies';
            }
        });
    }

    loadRizBlancs(): void {
        this.rizBlancService.getAllRizBlanc().subscribe({
            next: (rizBlancs) => {
                this.rizBlancs = rizBlancs;
            },
            error: (error) => {
                this.error = 'Erreur lors du chargement du riz blanc';
            }
        });
    }

    onSubmit(): void {
        if (this.commercialisationForm.valid) {
            this.loading = true;
            const commercialisation: Commercialisation = this.commercialisationForm.value;

            this.commercialisationService.createCommercialisation(commercialisation).subscribe({
                next: () => {
                    this.router.navigate(['/commercialisations']);
                },
                error: (error) => {
                    this.error = 'Erreur lors de la création de la commercialisation';
                    this.loading = false;
                }
            });
        }
    }

    onCancel(): void {
        this.router.navigate(['/commercialisations']);
    }
}
