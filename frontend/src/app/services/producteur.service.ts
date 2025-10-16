import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Producteur } from '../models/producteur.model';

@Injectable({
    providedIn: 'root'
})
export class ProducteurService {
    private apiUrl = 'http://localhost:8080/api/producteurs';

    constructor(private http: HttpClient) { }

    getAllProducteurs(): Observable<Producteur[]> {
        return this.http.get<Producteur[]>(this.apiUrl);
    }

    getProducteurById(id: number): Observable<Producteur> {
        return this.http.get<Producteur>(`${this.apiUrl}/${id}`);
    }

    getProducteursByZone(zoneId: number): Observable<Producteur[]> {
        return this.http.get<Producteur[]>(`${this.apiUrl}/zone/${zoneId}`);
    }

    createProducteur(producteur: Producteur): Observable<Producteur> {
        return this.http.post<Producteur>(this.apiUrl, producteur);
    }

    updateProducteur(id: number, producteur: Producteur): Observable<Producteur> {
        return this.http.put<Producteur>(`${this.apiUrl}/${id}`, producteur);
    }

    deleteProducteur(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }

    searchProducteurs(keyword: string): Observable<Producteur[]> {
        const params = new HttpParams().set('keyword', keyword);
        return this.http.get<Producteur[]>(`${this.apiUrl}/search`, { params });
    }

    checkProducteurExists(cin: string): Observable<boolean> {
        return this.http.get<boolean>(`${this.apiUrl}/exists/${cin}`);
    }
}
