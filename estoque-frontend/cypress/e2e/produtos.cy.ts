import { configurarInterceptadores } from '../support/interceptadores';

describe("produtos", () =>{
    it("listar produtos", () => {
        configurarInterceptadores();

        cy.visit("/produtos");
        cy.wait("@produtos");

        cy.dataCy("produto-lista").should("exist");
    });
});