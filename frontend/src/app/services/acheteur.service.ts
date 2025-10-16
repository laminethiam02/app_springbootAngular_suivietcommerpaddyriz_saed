import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Acheteur } from '../models/acheteur.model';

@Injectable({
    providedIn: 'root'
})
export class AcheteurService {
    private apiUrl = 'http://localhost:8080/api/acheteurs';

    constructor(private http: HttpClient) { }

    getAllAcheteurs(): Observable<Acheteur[]> {
        return this.http.get<Acheteur[]>(this.apiUrl);
    }

    getAcheteurById(id: number): Observable<Acheteur> {
        return this.http.get<Acheteur>(`${this.apiUrl}/${id}`);
    }

    getAcheteursByType(type: string): Observable<Acheteur[]> {
        return this.http.get<Acheteur[]>(`${this.apiUrl}/type/${type}`);
    }

    createAcheteur(acheteur: Acheteur): Observable<Acheteur> {
        return this.http.post<Acheteur>(this.apiUrl, acheteur);
    }

    updateAcheteur(id: number, acheteur: Acheteur): Observable<Acheteur> {
        return this.http.put<Acheteur>(`${this.apiUrl}/${id}`, acheteur);
    }

    deleteAcheteur(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }

    searchAcheteurs(keyword: string): Observable<Acheteur[]> {
        return this.http.get<Acheteur[]>(`${this.apiUrl}/search?keyword=${keyword}`);
    }
}
