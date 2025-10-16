import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Paddy } from '../models/paddy.model';

@Injectable({
    providedIn: 'root'
})
export class PaddyService {
    private apiUrl = 'http://localhost:8080/api/paddies';

    constructor(private http: HttpClient) { }

    getAllPaddies(): Observable<Paddy[]> {
        return this.http.get<Paddy[]>(this.apiUrl);
    }

    getPaddyById(id: number): Observable<Paddy> {
        return this.http.get<Paddy>(`${this.apiUrl}/${id}`);
    }

    getPaddiesByProducteur(producteurId: number): Observable<Paddy[]> {
        return this.http.get<Paddy[]>(`${this.apiUrl}/producteur/${producteurId}`);
    }

    createPaddy(paddy: Paddy): Observable<Paddy> {
        return this.http.post<Paddy>(this.apiUrl, paddy);
    }

    updatePaddy(id: number, paddy: Paddy): Observable<Paddy> {
        return this.http.put<Paddy>(`${this.apiUrl}/${id}`, paddy);
    }

    deletePaddy(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }

    searchPaddies(keyword: string): Observable<Paddy[]> {
        return this.http.get<Paddy[]>(`${this.apiUrl}/search?keyword=${keyword}`);
    }

    getTotalQuantiteByZone(zoneId: number): Observable<number> {
        return this.http.get<number>(`${this.apiUrl}/zone/${zoneId}/total-quantite`);
    }
}
