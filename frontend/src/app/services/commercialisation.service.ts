import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Commercialisation } from '../models/commercialisation.model';

@Injectable({
    providedIn: 'root'
})
export class CommercialisationService {
    private apiUrl = 'http://localhost:8080/api/commercialisations';

    constructor(private http: HttpClient) { }

    getAllCommercialisations(): Observable<Commercialisation[]> {
        return this.http.get<Commercialisation[]>(this.apiUrl);
    }

    getCommercialisationById(id: number): Observable<Commercialisation> {
        return this.http.get<Commercialisation>(`${this.apiUrl}/${id}`);
    }

    getCommercialisationsByAcheteur(acheteurId: number): Observable<Commercialisation[]> {
        return this.http.get<Commercialisation[]>(`${this.apiUrl}/acheteur/${acheteurId}`);
    }

    createCommercialisation(commercialisation: Commercialisation): Observable<Commercialisation> {
        return this.http.post<Commercialisation>(this.apiUrl, commercialisation);
    }

    updateCommercialisation(id: number, commercialisation: Commercialisation): Observable<Commercialisation> {
        return this.http.put<Commercialisation>(`${this.apiUrl}/${id}`, commercialisation);
    }

    deleteCommercialisation(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }

    searchCommercialisations(keyword: string): Observable<Commercialisation[]> {
        return this.http.get<Commercialisation[]>(`${this.apiUrl}/search?keyword=${keyword}`);
    }

    getTotalVentesByPeriod(start: string, end: string): Observable<number> {
        return this.http.get<number>(`${this.apiUrl}/total-ventes?start=${start}&end=${end}`);
    }
}
