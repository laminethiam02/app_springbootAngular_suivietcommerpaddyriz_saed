import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Transformation } from '../models/transformation.model';

@Injectable({
    providedIn: 'root'
})
export class TransformationService {
    private apiUrl = 'http://localhost:8080/api/transformations';

    constructor(private http: HttpClient) { }

    getAllTransformations(): Observable<Transformation[]> {
        return this.http.get<Transformation[]>(this.apiUrl);
    }

    getTransformationById(id: number): Observable<Transformation> {
        return this.http.get<Transformation>(`${this.apiUrl}/${id}`);
    }

    getTransformationsByTransformateur(transformateurId: number): Observable<Transformation[]> {
        return this.http.get<Transformation[]>(`${this.apiUrl}/transformateur/${transformateurId}`);
    }

    createTransformation(transformation: Transformation): Observable<Transformation> {
        return this.http.post<Transformation>(this.apiUrl, transformation);
    }

    updateTransformation(id: number, transformation: Transformation): Observable<Transformation> {
        return this.http.put<Transformation>(`${this.apiUrl}/${id}`, transformation);
    }

    deleteTransformation(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }

    searchTransformations(keyword: string): Observable<Transformation[]> {
        return this.http.get<Transformation[]>(`${this.apiUrl}/search?keyword=${keyword}`);
    }

    getTotalRizBlancByTransformateur(transformateurId: number): Observable<number> {
        return this.http.get<number>(`${this.apiUrl}/transformateur/${transformateurId}/total-rizblanc`);
    }
}
