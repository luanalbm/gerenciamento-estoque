CREATE TABLE categorias
(
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome      VARCHAR(100) NOT NULL UNIQUE,
    descricao TEXT,
    ativo     BOOLEAN      NOT NULL DEFAULT TRUE,
    criado_em DATETIME     NOT NULL
);

INSERT INTO categorias (nome, descricao, ativo, criado_em)
VALUES ('Eletrônicos', 'Produtos eletrônicos e tecnologia', TRUE, NOW()),
       ('Alimentos', 'Produtos alimentícios', TRUE, NOW()),
       ('Vestuário', 'Roupas e acessórios', TRUE, NOW()),
       ('Ferramentas', 'Ferramentas e equipamentos', TRUE, NOW());
