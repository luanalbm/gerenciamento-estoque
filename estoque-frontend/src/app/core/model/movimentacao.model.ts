export type TipoMovimentacao = 'ENTRADA' | 'SAIDA';

export interface Movimentacao {
  id: number;
  produtoId: number;
  produtoNome: string;
  tipo: TipoMovimentacao;
  quantidade: number;
  motivo?: string;
  criadoEm: string;
}

export interface MovimentacaoRequest {
  tipo: TipoMovimentacao;
  quantidade: number;
  motivo?: string;
}
