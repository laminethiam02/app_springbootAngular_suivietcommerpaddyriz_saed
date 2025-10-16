import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { UDA } from '../models/uda.model';

@Injectable({
    providedIn: 'root'
})
export class UDAService {
    private apiUrl = 'http://localhost:8080/api/udas';

    constructor(private http: HttpClient) { }

    getAllUDAs(): Observable<UDA[]> {
        return this.http.get<UDA[]>(this.apiUrl);
    }

    getUDAById(id: number): Observable<UDA> {
        return this.http.get<UDA>(`${this.apiUrl}/${id}`);
    }

    getUDAsByZone(zoneId: number): Observable<UDA[]> {
        return this.http.get<UDA[]>(`${this.apiUrl}/zone/${zoneId}`);
    }

    createUDA(uda: UDA): Observable<UDA> {
        return this.http.post<UDA>(this.apiUrl, uda);
    }

    updateUDA(id: number, uda: UDA): Observable<UDA> {
        return this.http.put<UDA>(`${this.apiUrl}/${id}`, uda);
    }

    deleteUDA(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }

    searchUDAs(keyword: string): Observable<UDA[]> {
        return this.http.get<UDA[]>(`${this.apiUrl}/search?keyword=${keyword}`);
    }

    checkUDAExists(numeroEnregistrement: string): Observable<boolean> {
        return this.http.get<boolean>(`${this.apiUrl}/exists/${numeroEnregistrement}`);
    }
}
