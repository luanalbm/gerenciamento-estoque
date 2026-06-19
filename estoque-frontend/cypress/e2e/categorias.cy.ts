import { configurarInterceptadores } from '../support/interceptadores';

describe("categorias", () =>{
    it("listar categorias", () => {
        configurarInterceptadores();

        cy.visit("/categorias");
        cy.wait("@categoriasAtivas");

        cy.dataCy("categoria-lista").should("exist");
    });
});