export interface Categoria {
  id: number;
  nome: string;
  descricao?: string;
  ativo: boolean;
  criadoEm: string;
}

export interface CategoriaRequest {
  nome: string;
  descricao?: string;
  ativo: boolean;
}
