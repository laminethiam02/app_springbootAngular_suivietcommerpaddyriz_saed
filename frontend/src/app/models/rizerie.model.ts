import { Transformateur } from './transformateur.model';

export class Rizerie extends Transformateur {
    numeroLicence: string;
    capacite: number;

    constructor(rizerie: Partial<Rizerie> = {}) {
        super(rizerie);
        this.numeroLicence = rizerie.numeroLicence || '';
        this.capacite = rizerie.capacite || 0;
    }
}
