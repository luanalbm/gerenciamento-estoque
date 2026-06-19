import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Movimentacao, MovimentacaoRequest } from '../model/movimentacao.model';
import { Pagina } from '../model/pagina.model';

@Injectable({ providedIn: 'root' })
export class MovimentacaoService {

  private readonly url = `${environment.apiUrl}/produtos`;

  constructor(private http: HttpClient) {}

  registrar(produtoId: number, request: MovimentacaoRequest): Observable<Movimentacao> {
    return this.http.post<Movimentacao>(`${this.url}/${produtoId}/movimentacoes`, request);
  }

  listarPorProduto(produtoId: number, pagina = 0, tamanho = 10): Observable<Pagina<Movimentacao>> {
    return this.http.get<Pagina<Movimentacao>>(`${this.url}/${produtoId}/movimentacoes`, {
      params: { page: pagina, size: tamanho, sort: 'criadoEm,desc' }
    });
  }
}
