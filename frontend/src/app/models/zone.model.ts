export class Zone {
    id?: number;
    code: string;
    nom: string;
    superficieTotale: number;

    constructor(zone: Partial<Zone> = {}) {
        this.id = zone.id;
        this.code = zone.code || '';
        this.nom = zone.nom || '';
        this.superficieTotale = zone.superficieTotale || 0;
    }
}
