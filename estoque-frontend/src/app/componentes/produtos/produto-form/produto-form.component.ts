import { Component, EventEmitter, Input, OnChanges, OnInit, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { DialogModule } from 'primeng/dialog';
import { ButtonModule } from 'primeng/button';
import { InputTextModule } from 'primeng/inputtext';
import { InputNumberModule } from 'primeng/inputnumber';
import { InputTextareaModule } from 'primeng/inputtextarea';
import { DropdownModule } from 'primeng/dropdown';
import { InputSwitchModule } from 'primeng/inputswitch';
import { BadgeModule } from 'primeng/badge';
import { TooltipModule } from 'primeng/tooltip';
import { MessageService } from 'primeng/api';
import { Produto } from '../../../core/model/produto.model';
import { Categoria } from '../../../core/model/categoria.model';
import { ProdutoService } from '../../../core/services/produto.service';
import { CategoriaService } from '../../../core/services/categoria.service';

@Component({
  selector: 'app-produto-form',
  standalone: true,
  imports: [
    CommonModule, ReactiveFormsModule,
    DialogModule, ButtonModule, InputTextModule, InputNumberModule,
    InputTextareaModule, DropdownModule, InputSwitchModule,
    BadgeModule, TooltipModule
  ],
  templateUrl: './produto-form.component.html',
  styleUrl: './produto-form.component.scss'
})
export class ProdutoFormComponent implements OnInit, OnChanges {

  @Input() visivel = false;
  @Input() produto: Produto | null = null;
  @Output() fechar = new EventEmitter<boolean>();

  form!: FormGroup;
  categorias: Categoria[] = [];
  salvando = false;

  constructor(
    private fb: FormBuilder,
    private produtoService: ProdutoService,
    private categoriaService: CategoriaService,
    private messageService: MessageService
  ) {}

  ngOnInit(): void {
    this.construirForm();
    this.carregarCategorias();
  }

  ngOnChanges(): void {
    if (this.form) {
      this.produto ? this.form.patchValue({ ...this.produto, categoriaId: this.produto.categoriaId })
                   : this.form.reset({ ativo: true });
    }
  }

  get titulo(): string {
    return this.produto ? 'Editar Produto' : 'Novo Produto';
  }

  salvar(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.salvando = true;
    const request = this.form.value;
    const operacao = this.produto
      ? this.produtoService.atualizar(this.produto.id, request)
      : this.produtoService.criar(request);

    operacao.subscribe({
      next: () => {
        this.messageService.add({
          severity: 'success',
          summary: 'Sucesso',
          detail: `Produto ${this.produto ? 'atualizado' : 'criado'} com sucesso`
        });
        this.salvando = false;
        this.fechar.emit(true);
      },
      error: err => {
        this.salvando = false;
        if (err.status === 422) {
          const campos = err.error?.campos ?? {};
          Object.entries(campos).forEach(([campo, msg]) => {
            this.form.get(campo)?.setErrors({ servidor: msg });
          });
        }
      }
    });
  }

  cancelar(): void {
    this.fechar.emit(false);
  }

  erroVisivel(campo: string): boolean {
    const control = this.form.get(campo);
    return !!(control?.invalid && control?.touched);
  }

  mensagemErro(campo: string): string {
    const ctrl = this.form.get(campo);
    if (!ctrl?.errors) return '';
    if (ctrl.errors['required']) return 'Campo obrigatório';
    if (ctrl.errors['minlength']) return 'Muito curto';
    if (ctrl.errors['min']) return 'Valor deve ser maior que zero';
    if (ctrl.errors['servidor']) return ctrl.errors['servidor'];
    return 'Valor inválido';
  }

  private construirForm(): void {
    this.form = this.fb.group({
      sku: ['', [Validators.required, Validators.maxLength(50)]],
      nome: ['', [Validators.required, Validators.maxLength(200)]],
      descricao: [''],
      preco: [null, [Validators.required, Validators.min(0.01)]],
      categoriaId: [null, Validators.required],
      ativo: [true]
    });
  }

  private carregarCategorias(): void {
    this.categoriaService.listarAtivas().subscribe(categorias => this.categorias = categorias);
  }
}
