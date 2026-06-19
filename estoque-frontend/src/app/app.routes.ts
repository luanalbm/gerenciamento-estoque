import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', redirectTo: 'produtos', pathMatch: 'full' },
  {
    path: 'produtos',
    loadComponent: () =>
      import('./componentes/produtos/produto-lista/produto-lista.component')
        .then(m => m.ProdutoListaComponent)
  },
  {
    path: 'categorias',
    loadComponent: () =>
      import('./componentes/categorias/categoria-lista/categoria-lista.component')
        .then(m => m.CategoriaListaComponent)
  }
];
