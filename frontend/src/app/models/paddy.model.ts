export class Paddy {
    id?: number;
    quantite: number;
    prixAchat: number;
    dateProduction: string;
    qualite: string;
    humidite: number;
    producteurId?: number;
    producteurNom?: string;

    constructor(paddy: Partial<Paddy> = {}) {
        this.id = paddy.id;
        this.quantite = paddy.quantite || 0;
        this.prixAchat = paddy.prixAchat || 0;
        this.dateProduction = paddy.dateProduction || '';
        this.qualite = paddy.qualite || '';
        this.humidite = paddy.humidite || 0;
        this.producteurId = paddy.producteurId;
        this.producteurNom = paddy.producteurNom;
    }
}
