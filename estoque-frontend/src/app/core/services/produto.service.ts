import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Produto, ProdutoFiltro, ProdutoRequest } from '../model/produto.model';
import { Pagina } from '../model/pagina.model';

@Injectable({ providedIn: 'root' })
export class ProdutoService {

  private readonly url = `${environment.apiUrl}/produtos`;

  constructor(private http: HttpClient) {}

  listar(filtro: ProdutoFiltro): Observable<Pagina<Produto>> {
    let params = new HttpParams()
      .set('page', filtro.page ?? 0)
      .set('size', filtro.size ?? 10);

    if (filtro.sort) params = params.set('sort', filtro.sort);
    if (filtro.nome) params = params.set('nome', filtro.nome);
    if (filtro.categoriaId != null) params = params.set('categoriaId', filtro.categoriaId);
    if (filtro.ativo != null) params = params.set('ativo', filtro.ativo);

    return this.http.get<Pagina<Produto>>(this.url, { params });
  }

  buscarPorId(id: number): Observable<Produto> {
    return this.http.get<Produto>(`${this.url}/${id}`);
  }

  criar(request: ProdutoRequest): Observable<Produto> {
    return this.http.post<Produto>(this.url, request);
  }

  atualizar(id: number, request: ProdutoRequest): Observable<Produto> {
    return this.http.put<Produto>(`${this.url}/${id}`, request);
  }

  deletar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}
