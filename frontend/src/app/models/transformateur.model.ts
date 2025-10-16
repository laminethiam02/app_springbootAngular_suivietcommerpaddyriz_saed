export class Transformateur {
    id?: number;
    nom: string;
    localisation: string;
    zoneId?: number;
    zoneNom?: string;

    constructor(transformateur: Partial<Transformateur> = {}) {
        this.id = transformateur.id;
        this.nom = transformateur.nom || '';
        this.localisation = transformateur.localisation || '';
        this.zoneId = transformateur.zoneId;
        this.zoneNom = transformateur.zoneNom;
    }
}
