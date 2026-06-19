export interface Produto {
  id: number;
  sku: string;
  nome: string;
  descricao?: string;
  preco: number;
  quantidadeEstoque: number;
  categoriaId: number;
  categoriaNome: string;
  ativo: boolean;
  criadoEm: string;
  atualizadoEm: string;
}

export interface ProdutoRequest {
  sku: string;
  nome: string;
  descricao?: string;
  preco: number;
  categoriaId: number;
  ativo: boolean;
}

export interface ProdutoFiltro {
  nome?: string;
  categoriaId?: number;
  ativo?: boolean;
  page?: number;
  size?: number;
  sort?: string;
}
