export class RizBlanc {
    id?: number;
    quantite: number;
    prixAchat: number;
    dateTransformation: string;
    qualite: string;
    tauxBrisure: number;
    transformationId?: number;

    constructor(rizBlanc: Partial<RizBlanc> = {}) {
        this.id = rizBlanc.id;
        this.quantite = rizBlanc.quantite || 0;
        this.prixAchat = rizBlanc.prixAchat || 0;
        this.dateTransformation = rizBlanc.dateTransformation || '';
        this.qualite = rizBlanc.qualite || '';
        this.tauxBrisure = rizBlanc.tauxBrisure || 0;
        this.transformationId = rizBlanc.transformationId;
    }
}
