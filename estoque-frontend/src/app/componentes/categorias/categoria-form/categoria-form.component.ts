import { Component, EventEmitter, Input, OnChanges, OnInit, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { DialogModule } from 'primeng/dialog';
import { ButtonModule } from 'primeng/button';
import { InputTextModule } from 'primeng/inputtext';
import { InputTextareaModule } from 'primeng/inputtextarea';
import { InputSwitchModule } from 'primeng/inputswitch';
import { MessageService } from 'primeng/api';
import { Categoria } from '../../../core/model/categoria.model';
import { CategoriaService } from '../../../core/services/categoria.service';

@Component({
  selector: 'app-categoria-form',
  standalone: true,
  imports: [
    CommonModule, ReactiveFormsModule,
    DialogModule, ButtonModule, InputTextModule, InputTextareaModule, InputSwitchModule
  ],
  templateUrl: './categoria-form.component.html',
  styleUrl: './categoria-form.component.scss'
})
export class CategoriaFormComponent implements OnInit, OnChanges {

  @Input() visivel = false;
  @Input() categoria: Categoria | null = null;
  @Output() fechar = new EventEmitter<boolean>();

  form!: FormGroup;
  salvando = false;

  constructor(
    private fb: FormBuilder,
    private categoriaService: CategoriaService,
    private messageService: MessageService
  ) {}

  ngOnInit(): void {
    this.construirForm();
  }

  ngOnChanges(): void {
    if (this.form) {
      this.categoria
        ? this.form.patchValue(this.categoria)
        : this.form.reset({ ativo: true });
    }
  }

  get titulo(): string {
    return this.categoria ? 'Editar Categoria' : 'Nova Categoria';
  }

  salvar(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.salvando = true;
    const request = this.form.value;
    const operacao = this.categoria
      ? this.categoriaService.atualizar(this.categoria.id, request)
      : this.categoriaService.criar(request);

    operacao.subscribe({
      next: () => {
        this.messageService.add({
          severity: 'success',
          summary: 'Sucesso',
          detail: `Categoria ${this.categoria ? 'atualizada' : 'criada'} com sucesso`
        });
        this.salvando = false;
        this.fechar.emit(true);
      },
      error: err => {
        this.salvando = false;
        if (err.status === 409) {
          this.form.get('nome')?.setErrors({ servidor: err.error?.detail });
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
    if (ctrl.errors['servidor']) return ctrl.errors['servidor'];
    return 'Valor inválido';
  }

  private construirForm(): void {
    this.form = this.fb.group({
      nome: ['', [Validators.required, Validators.maxLength(100)]],
      descricao: [''],
      ativo: [true]
    });
  }
}
