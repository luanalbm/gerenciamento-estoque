import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { TableModule, TableLazyLoadEvent } from 'primeng/table';
import { ButtonModule } from 'primeng/button';
import { InputTextModule } from 'primeng/inputtext';
import { DropdownModule } from 'primeng/dropdown';
import { TagModule } from 'primeng/tag';
import { BadgeModule } from 'primeng/badge';
import { ChipModule } from 'primeng/chip';
import { CardModule } from 'primeng/card';
import { ToolbarModule } from 'primeng/toolbar';
import { IconFieldModule } from 'primeng/iconfield';
import { InputIconModule } from 'primeng/inputicon';
import { TooltipModule } from 'primeng/tooltip';
import { ConfirmDialogModule } from 'primeng/confirmdialog';
import { ToastModule } from 'primeng/toast';
import { ConfirmationService, MessageService } from 'primeng/api';
import { Produto } from '../../../core/model/produto.model';
import { Categoria } from '../../../core/model/categoria.model';
import { ProdutoService } from '../../../core/services/produto.service';
import { CategoriaService } from '../../../core/services/categoria.service';
import { ProdutoFormComponent } from '../produto-form/produto-form.component';
import { MovimentacaoFormComponent } from '../movimentacao-form/movimentacao-form.component';

@Component({
  selector: 'app-produto-lista',
  standalone: true,
  imports: [
    CommonModule, FormsModule,
    TableModule, ButtonModule, InputTextModule, DropdownModule,
    TagModule, BadgeModule, ChipModule, CardModule, ToolbarModule,
    IconFieldModule, InputIconModule, TooltipModule,
    ConfirmDialogModule, ToastModule,
    ProdutoFormComponent, MovimentacaoFormComponent
  ],
  templateUrl: './produto-lista.component.html',
  styleUrl: './produto-lista.component.scss'
})
export class ProdutoListaComponent implements OnInit {

  produtos: Produto[] = [];
  total = 0;
  carregando = false;

  paginaAtual = 0;
  tamanhoPagina = 10;
  ordenacao = 'nome,asc';

  filtroNome = '';
  filtroCategoria: number | null = null;
  filtroAtivo: boolean | null = null;

  categorias: Categoria[] = [];
  opcoesStatus = [
    { label: 'Todos', value: null },
    { label: 'Ativo', value: true },
    { label: 'Inativo', value: false }
  ];

  produtoSelecionado: Produto | null = null;
  exibirFormulario = false;
  exibirMovimentacao = false;

  constructor(
    private produtoService: ProdutoService,
    private categoriaService: CategoriaService,
    private confirmationService: ConfirmationService,
    private messageService: MessageService
  ) {}

  ngOnInit(): void {
    this.carregarCategorias();
  }

  carregarCategorias(): void {
    this.categoriaService.listarAtivas().subscribe(cats => {
      this.categorias = [{ id: 0, nome: 'Todas', ativo: true, criadoEm: '' }, ...cats];
    });
  }

  carregarProdutos(event?: TableLazyLoadEvent): void {
    this.carregando = true;

    if (event) {
      this.paginaAtual = Math.floor((event.first ?? 0) / (event.rows ?? 10));
      this.tamanhoPagina = event.rows ?? 10;

      if (event.sortField) {
        const direcao = event.sortOrder === 1 ? 'asc' : 'desc';
        this.ordenacao = `${event.sortField},${direcao}`;
      }
    }

    this.produtoService.listar({
      nome: this.filtroNome || undefined,
      categoriaId: this.filtroCategoria || undefined,
      ativo: this.filtroAtivo ?? undefined,
      page: this.paginaAtual,
      size: this.tamanhoPagina,
      sort: this.ordenacao
    }).subscribe({
      next: pagina => {
        this.produtos = pagina.content;
        this.total = pagina.totalElements;
        this.carregando = false;
      },
      error: () => { this.carregando = false; }
    });
  }

  aplicarFiltros(): void {
    this.paginaAtual = 0;
    this.carregarProdutos();
  }

  limparFiltros(): void {
    this.filtroNome = '';
    this.filtroCategoria = null;
    this.filtroAtivo = null;
    this.aplicarFiltros();
  }

  abrirFormulario(produto?: Produto): void {
    this.produtoSelecionado = produto ?? null;
    this.exibirFormulario = true;
  }

  fecharFormulario(recarregar: boolean): void {
    this.exibirFormulario = false;
    this.produtoSelecionado = null;
    if (recarregar) this.carregarProdutos();
  }

  abrirMovimentacao(produto: Produto): void {
    this.produtoSelecionado = produto;
    this.exibirMovimentacao = true;
  }

  fecharMovimentacao(recarregar: boolean): void {
    this.exibirMovimentacao = false;
    this.produtoSelecionado = null;
    if (recarregar) this.carregarProdutos();
  }

  confirmarExclusao(produto: Produto): void {
    this.confirmationService.confirm({
      message: `Deseja desativar o produto "${produto.nome}"?`,
      header: 'Confirmar Desativação',
      icon: 'pi pi-exclamation-triangle',
      acceptLabel: 'Sim, desativar',
      rejectLabel: 'Cancelar',
      accept: () => this.excluirProduto(produto)
    });
  }

  private excluirProduto(produto: Produto): void {
    this.produtoService.deletar(produto.id).subscribe({
      next: () => {
        this.messageService.add({
          severity: 'success',
          summary: 'Produto desativado',
          detail: `"${produto.nome}" foi desativado com sucesso`
        });
        this.carregarProdutos();
      }
    });
  }
}
