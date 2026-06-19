import { Component, EventEmitter, Input, OnChanges, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { DialogModule } from 'primeng/dialog';
import { ButtonModule } from 'primeng/button';
import { InputNumberModule } from 'primeng/inputnumber';
import { InputTextareaModule } from 'primeng/inputtextarea';
import { InputTextModule } from 'primeng/inputtext';
import { BadgeModule } from 'primeng/badge';
import { MessageService } from 'primeng/api';
import { Produto } from '../../../core/model/produto.model';
import { MovimentacaoService } from '../../../core/services/movimentacao.service';

@Component({
  selector: 'app-movimentacao-form',
  standalone: true,
  imports: [
    CommonModule, ReactiveFormsModule,
    DialogModule, ButtonModule, InputNumberModule,
    InputTextareaModule, InputTextModule, BadgeModule
  ],
  templateUrl: './movimentacao-form.component.html',
  styleUrl: './movimentacao-form.component.scss'
})
export class MovimentacaoFormComponent implements OnChanges {

  @Input() visivel = false;
  @Input() produto: Produto | null = null;
  @Output() fechar = new EventEmitter<boolean>();

  form!: FormGroup;
  salvando = false;

  tiposMovimentacao = [
    { label: 'Entrada', value: 'ENTRADA' },
    { label: 'Saída', value: 'SAIDA' }
  ];

  constructor(
    private fb: FormBuilder,
    private movimentacaoService: MovimentacaoService,
    private messageService: MessageService
  ) {
    this.construirForm();
  }

  ngOnChanges(): void {
    if (this.visivel) {
      this.form.reset({ tipo: 'ENTRADA' });
    }
  }

  registrar(): void {
    if (this.form.invalid || !this.produto) {
      this.form.markAllAsTouched();
      return;
    }
    this.salvando = true;

    this.movimentacaoService.registrar(this.produto.id, this.form.value).subscribe({
      next: mov => {
        const acao = mov.tipo === 'ENTRADA' ? 'Entrada' : 'Saída';
        this.messageService.add({
          severity: 'success',
          summary: `${acao} registrada`,
          detail: `${mov.quantidade} unidade(s) — estoque atualizado`
        });
        this.salvando = false;
        this.fechar.emit(true);
      },
      error: err => {
        this.salvando = false;
        if (err.status === 422) {
          this.messageService.add({
            severity: 'error',
            summary: 'Estoque insuficiente',
            detail: err.error?.detail ?? 'Não foi possível registrar a movimentação'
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

  private construirForm(): void {
    this.form = this.fb.group({
      tipo: ['ENTRADA', Validators.required],
      quantidade: [null, [Validators.required, Validators.min(1)]],
      motivo: ['']
    });
  }
}
