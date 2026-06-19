import './commands';

declare global {
  namespace Cypress {
    interface Chainable {
      setupTestState(options: {
        date?: Date;
        interceptors?: Array<{
          method: 'GET' | 'POST' | 'PUT' | 'DELETE' | 'PATCH';
          url: string | RegExp;
          fixture: string;
          alias: string;
        }>;
        initialUrl?: string;
      }): Chainable<void>;
    }
  }
}

beforeEach(() => {
  cy.window().then((win) => {
    win.sessionStorage.clear();
    win.localStorage.clear();
  });

  cy.on('uncaught:exception', (err) => {
    console.error('Uncaught exception:', err);
    return false;
  });
});

Cypress.Commands.add('setupTestState', (options: {
  date?: Date;
  interceptors?: Array<{
    method: 'GET' | 'POST' | 'PUT' | 'DELETE' | 'PATCH';
    url: string | RegExp;
    fixture: string;
    alias: string;
  }>;
  initialUrl?: string;
}) => {
  if (options.date) {
    cy.clock(options.date, ['Date']);
  }

  if (options.interceptors) {
    options.interceptors.forEach(({ method, url, fixture, alias }) => {
      cy.intercept(method, url, { fixture }).as(alias);
    });
  }

  if (options.initialUrl) {
    cy.visit(options.initialUrl);
  }

  if (options.interceptors) {
    cy.wait(
      options.interceptors.map(({ alias }) => `@${alias}` as `@${string}`)
    );
  }
});
