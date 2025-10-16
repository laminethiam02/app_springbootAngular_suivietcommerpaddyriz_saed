export class Commercialisation {
    id?: number;
    dateVente: string;
    quantiteVendue: number;
    prixVente: number;
    modePaiement: string;
    statut: string;
    paddyId?: number;
    rizBlancId?: number;
    acheteurId?: number;
    acheteurNom?: string;

    constructor(commercialisation: Partial<Commercialisation> = {}) {
        this.id = commercialisation.id;
        this.dateVente = commercialisation.dateVente || '';
        this.quantiteVendue = commercialisation.quantiteVendue || 0;
        this.prixVente = commercialisation.prixVente || 0;
        this.modePaiement = commercialisation.modePaiement || '';
        this.statut = commercialisation.statut || '';
        this.paddyId = commercialisation.paddyId;
        this.rizBlancId = commercialisation.rizBlancId;
        this.acheteurId = commercialisation.acheteurId;
        this.acheteurNom = commercialisation.acheteurNom;
    }
}
