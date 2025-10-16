export class Producteur {
    id?: number;
    nom: string;
    prenom: string;
    cin: string; // Changé de CIN à cin pour correspondre au backend
    localisation: string;
    zoneId?: number;
    zoneNom?: string;

    constructor(producteur: Partial<Producteur> = {}) {
        this.id = producteur.id;
        this.nom = producteur.nom || '';
        this.prenom = producteur.prenom || '';
        this.cin = producteur.cin || ''; // Changé de CIN à cin
        this.localisation = producteur.localisation || '';
        this.zoneId = producteur.zoneId;
        this.zoneNom = producteur.zoneNom;
    }
}
