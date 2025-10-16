import { Transformateur } from './transformateur.model';

export class UDA extends Transformateur {
    numeroEnregistrement: string;
    nomPresident: string;
    nombreMembres: number;

    constructor(uda: Partial<UDA> = {}) {
        super(uda);
        this.numeroEnregistrement = uda.numeroEnregistrement || '';
        this.nomPresident = uda.nomPresident || '';
        this.nombreMembres = uda.nombreMembres || 0;
    }
}
