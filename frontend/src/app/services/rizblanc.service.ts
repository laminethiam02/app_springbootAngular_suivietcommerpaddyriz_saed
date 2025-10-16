import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { RizBlanc } from '../models/rizblanc.model';

@Injectable({
    providedIn: 'root'
})
export class RizBlancService {
    private apiUrl = 'http://localhost:8080/api/rizblanc';

    constructor(private http: HttpClient) { }

    getAllRizBlanc(): Observable<RizBlanc[]> {
        return this.http.get<RizBlanc[]>(this.apiUrl);
    }

    getRizBlancById(id: number): Observable<RizBlanc> {
        return this.http.get<RizBlanc>(`${this.apiUrl}/${id}`);
    }

    createRizBlanc(rizBlanc: RizBlanc): Observable<RizBlanc> {
        return this.http.post<RizBlanc>(this.apiUrl, rizBlanc);
    }

    updateRizBlanc(id: number, rizBlanc: RizBlanc): Observable<RizBlanc> {
        return this.http.put<RizBlanc>(`${this.apiUrl}/${id}`, rizBlanc);
    }

    deleteRizBlanc(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }

    searchRizBlanc(keyword: string): Observable<RizBlanc[]> {
        return this.http.get<RizBlanc[]>(`${this.apiUrl}/search?keyword=${keyword}`);
    }

    getTotalQuantite(): Observable<number> {
        return this.http.get<number>(`${this.apiUrl}/total-quantite`);
    }

    getAverageTauxBrisure(): Observable<number> {
        return this.http.get<number>(`${this.apiUrl}/average-taux-brisure`);
    }
}
