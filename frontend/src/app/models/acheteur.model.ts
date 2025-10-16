export class Acheteur {
    id?: number;
    nom: string;
    type: string;
    contact: string;
    localisation: string;

    constructor(acheteur: Partial<Acheteur> = {}) {
        this.id = acheteur.id;
        this.nom = acheteur.nom || '';
        this.type = acheteur.type || '';
        this.contact = acheteur.contact || '';
        this.localisation = acheteur.localisation || '';
    }
}
