export function configurarInterceptadores(): void {
  cy.globalInterceptor('GET', '**/api/categorias/ativas', 'categorias.json', 'categoriasAtivas');
  cy.globalInterceptor('GET', '**/api/produtos?page=0&size=10&sort=nome,asc', 'produtos.json', 'produtos');
}
