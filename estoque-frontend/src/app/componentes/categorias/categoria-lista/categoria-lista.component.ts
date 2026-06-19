import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { TableModule } from 'primeng/table';
import { ButtonModule } from 'primeng/button';
import { TagModule } from 'primeng/tag';
import { TooltipModule } from 'primeng/tooltip';
import { ConfirmDialogModule } from 'primeng/confirmdialog';
import { ToastModule } from 'primeng/toast';
import { ConfirmationService, MessageService } from 'primeng/api';
import { Categoria } from '../../../core/model/categoria.model';
import { CategoriaService } from '../../../core/services/categoria.service';
import { CategoriaFormComponent } from '../categoria-form/categoria-form.component';

@Component({
  selector: 'app-categoria-lista',
  standalone: true,
  imports: [
    CommonModule,
    TableModule, ButtonModule, TagModule, TooltipModule,
    ConfirmDialogModule, ToastModule,
    CategoriaFormComponent
  ],
  templateUrl: './categoria-lista.component.html',
  styleUrl: './categoria-lista.component.scss'
})
export class CategoriaListaComponent implements OnInit {

  categorias: Categoria[] = [];
  total = 0;
  carregando = false;

  categoriaSelecionada: Categoria | null = null;
  exibirFormulario = false;

  constructor(
    private categoriaService: CategoriaService,
    private confirmationService: ConfirmationService,
    private messageService: MessageService
  ) {}

  ngOnInit(): void {
    this.carregarCategorias();
  }

  carregarCategorias(): void {
    this.carregando = true;
    this.categoriaService.listarAtivas().subscribe({
      next: categorias => {
        this.categorias = categorias;
        this.total = categorias.length;
        this.carregando = false;
      },
      error: () => { this.carregando = false; }
    });
  }

  abrirFormulario(categoria?: Categoria): void {
    this.categoriaSelecionada = categoria ?? null;
    this.exibirFormulario = true;
  }

  fecharFormulario(recarregar: boolean): void {
    this.exibirFormulario = false;
    this.categoriaSelecionada = null;
    if (recarregar) this.carregarCategorias();
  }

  confirmarExclusao(categoria: Categoria): void {
    this.confirmationService.confirm({
      message: `Deseja excluir a categoria "${categoria.nome}"?`,
      header: 'Confirmar Exclusão',
      icon: 'pi pi-exclamation-triangle',
      acceptLabel: 'Sim, excluir',
      rejectLabel: 'Cancelar',
      accept: () => this.excluirCategoria(categoria)
    });
  }

  private excluirCategoria(categoria: Categoria): void {
    this.categoriaService.deletar(categoria.id).subscribe({
      next: () => {
        this.messageService.add({
          severity: 'success',
          summary: 'Categoria excluída',
          detail: `"${categoria.nome}" foi removida`
        });
        this.carregarCategorias();
      }
    });
  }
}
