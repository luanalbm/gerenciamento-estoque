CREATE TABLE movimentacoes_estoque
(
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    produto_id BIGINT      NOT NULL,
    tipo       VARCHAR(10) NOT NULL,
    quantidade INT         NOT NULL,
    motivo     TEXT,
    criado_em  DATETIME    NOT NULL,
    CONSTRAINT fk_movimentacao_produto FOREIGN KEY (produto_id) REFERENCES produtos (id)
);