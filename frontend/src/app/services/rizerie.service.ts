import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Rizerie } from '../models/rizerie.model';

@Injectable({
    providedIn: 'root'
})
export class RizerieService {
    private apiUrl = 'http://localhost:8080/api/rizeries';

    constructor(private http: HttpClient) { }

    getAllRizeries(): Observable<Rizerie[]> {
        return this.http.get<Rizerie[]>(this.apiUrl);
    }

    getRizerieById(id: number): Observable<Rizerie> {
        return this.http.get<Rizerie>(`${this.apiUrl}/${id}`);
    }

    getRizeriesByZone(zoneId: number): Observable<Rizerie[]> {
        return this.http.get<Rizerie[]>(`${this.apiUrl}/zone/${zoneId}`);
    }

    createRizerie(rizerie: Rizerie): Observable<Rizerie> {
        return this.http.post<Rizerie>(this.apiUrl, rizerie);
    }

    updateRizerie(id: number, rizerie: Rizerie): Observable<Rizerie> {
        return this.http.put<Rizerie>(`${this.apiUrl}/${id}`, rizerie);
    }

    deleteRizerie(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }

    searchRizeries(keyword: string): Observable<Rizerie[]> {
        return this.http.get<Rizerie[]>(`${this.apiUrl}/search?keyword=${keyword}`);
    }

    checkRizerieExists(numeroLicence: string): Observable<boolean> {
        return this.http.get<boolean>(`${this.apiUrl}/exists/${numeroLicence}`);
    }
}
