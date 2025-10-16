export class Transformation {
    id?: number;
    dateTransformation: string;
    quantitePaddyUtilise: number;
    quantiteRizBlancObtenu: number;
    coefficientTransformation: number;
    rendement: number;
    observations: string;
    transformateurId?: number;
    transformateurNom?: string;
    paddyId?: number;
    rizBlancId?: number;

    constructor(transformation: Partial<Transformation> = {}) {
        this.id = transformation.id;
        this.dateTransformation = transformation.dateTransformation || '';
        this.quantitePaddyUtilise = transformation.quantitePaddyUtilise || 0;
        this.quantiteRizBlancObtenu = transformation.quantiteRizBlancObtenu || 0;
        this.coefficientTransformation = transformation.coefficientTransformation || 0;
        this.rendement = transformation.rendement || 0;
        this.observations = transformation.observations || '';
        this.transformateurId = transformation.transformateurId;
        this.transformateurNom = transformation.transformateurNom;
        this.paddyId = transformation.paddyId;
        this.rizBlancId = transformation.rizBlancId;
    }
}
