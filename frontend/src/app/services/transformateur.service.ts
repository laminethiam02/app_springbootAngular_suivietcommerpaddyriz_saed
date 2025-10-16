import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Transformateur } from '../models/transformateur.model';

@Injectable({
    providedIn: 'root'
})
export class TransformateurService {
    private apiUrl = 'http://localhost:8080/api/transformateurs';

    constructor(private http: HttpClient) { }

    getAllTransformateurs(): Observable<Transformateur[]> {
        return this.http.get<Transformateur[]>(this.apiUrl);
    }

    getTransformateurById(id: number): Observable<Transformateur> {
        return this.http.get<Transformateur>(`${this.apiUrl}/${id}`);
    }

    getTransformateursByZone(zoneId: number): Observable<Transformateur[]> {
        return this.http.get<Transformateur[]>(`${this.apiUrl}/zone/${zoneId}`);
    }

    createTransformateur(transformateur: Transformateur): Observable<Transformateur> {
        return this.http.post<Transformateur>(this.apiUrl, transformateur);
    }

    updateTransformateur(id: number, transformateur: Transformateur): Observable<Transformateur> {
        return this.http.put<Transformateur>(`${this.apiUrl}/${id}`, transformateur);
    }

    deleteTransformateur(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }

    searchTransformateurs(keyword: string): Observable<Transformateur[]> {
        return this.http.get<Transformateur[]>(`${this.apiUrl}/search?keyword=${keyword}`);
    }
}
