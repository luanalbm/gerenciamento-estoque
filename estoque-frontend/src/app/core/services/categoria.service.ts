import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Categoria, CategoriaRequest } from '../model/categoria.model';
import { Pagina } from '../model/pagina.model';

@Injectable({ providedIn: 'root' })
export class CategoriaService {

  private readonly url = `${environment.apiUrl}/categorias`;

  constructor(private http: HttpClient) {}

  listar(pagina = 0, tamanho = 10): Observable<Pagina<Categoria>> {
    return this.http.get<Pagina<Categoria>>(this.url, {
      params: { page: pagina, size: tamanho, sort: 'nome' }
    });
  }

  listarAtivas(): Observable<Categoria[]> {
    return this.http.get<Categoria[]>(`${this.url}/ativas`);
  }

  buscarPorId(id: number): Observable<Categoria> {
    return this.http.get<Categoria>(`${this.url}/${id}`);
  }

  criar(request: CategoriaRequest): Observable<Categoria> {
    return this.http.post<Categoria>(this.url, request);
  }

  atualizar(id: number, request: CategoriaRequest): Observable<Categoria> {
    return this.http.put<Categoria>(`${this.url}/${id}`, request);
  }

  deletar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}
