import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { MessageService } from 'primeng/api';
import { catchError, throwError } from 'rxjs';

export const erroInterceptor: HttpInterceptorFn = (req, next) => {
  const messageService = inject(MessageService);

  return next(req).pipe(
    catchError(error => {
      const detalhe = error.error?.detail ?? error.error?.message ?? 'Erro inesperado. Tente novamente.';
      const titulo = error.error?.title ?? 'Erro';

      if (error.status !== 422) {
        messageService.add({ severity: 'error', summary: titulo, detail: detalhe, life: 5000 });
      }

      return throwError(() => error);
    })
  );
};
