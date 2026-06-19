CREATE TABLE produtos
(
    id                 BIGINT AUTO_INCREMENT PRIMARY KEY,
    sku                VARCHAR(50)    NOT NULL UNIQUE,
    nome               VARCHAR(200)   NOT NULL,
    descricao          TEXT,
    preco              DECIMAL(10, 2) NOT NULL,
    quantidade_estoque INT            NOT NULL DEFAULT 0,
    categoria_id       BIGINT         NOT NULL,
    ativo              BOOLEAN        NOT NULL DEFAULT TRUE,
    versao             BIGINT         NOT NULL DEFAULT 0,
    criado_em          DATETIME       NOT NULL,
    atualizado_em      DATETIME,
    CONSTRAINT fk_produto_categoria FOREIGN KEY (categoria_id) REFERENCES categorias (id)
);

INSERT INTO produtos (sku, nome, descricao, preco, quantidade_estoque, categoria_id, ativo, versao,
                      criado_em,
                      atualizado_em)
VALUES ('ELET-001', 'Smartphone Samsung Galaxy', 'Smartphone Android 256GB', 1299.90, 50, 1, TRUE,
        0, NOW(), NOW()),
       ('ELET-002', 'Notebook Dell Inspiron', 'Notebook i7, 16GB RAM SSD', 3499.90, 20, 1, TRUE, 0,
        NOW(), NOW()),
       ('ALIM-001', 'Arroz Branco 5kg', 'Arroz branco', 25.90, 200, 2, TRUE, 0, NOW(), NOW()),
       ('ALIM-002', 'Feijão Carioca 1kg', 'Feijão carioca', 9.90, 150, 2, TRUE, 0, NOW(), NOW()),
       ('VEST-001', 'Camiseta Polo Masculina', 'Camiseta polo algodão', 89.90, 100, 3, TRUE, 0,
        NOW(), NOW()),
       ('FERR-001', 'Furadeira Bosch', 'Furadeira elétrica', 349.90, 30, 4, TRUE, 0, NOW(), NOW());
