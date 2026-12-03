-- Banco de dados do Sistema de Leiloes (MySQL/MariaDB)
CREATE DATABASE IF NOT EXISTS uc11
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_general_ci;

USE uc11;

CREATE TABLE IF NOT EXISTS produtos (
    id INT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(255) NOT NULL,
    valor INT NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'A Venda',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Dados demonstrativos sao inseridos somente quando a tabela estiver vazia.
INSERT INTO produtos (nome, valor, status)
SELECT 'PS4', 1500, 'Vendido'
WHERE NOT EXISTS (SELECT 1 FROM produtos);

INSERT INTO produtos (nome, valor, status)
SELECT 'Xbox 360', 800, 'Vendido'
WHERE (SELECT COUNT(*) FROM produtos) = 1;

INSERT INTO produtos (nome, valor, status)
SELECT 'Iphone 12', 4800, 'Vendido'
WHERE (SELECT COUNT(*) FROM produtos) = 2;

INSERT INTO produtos (nome, valor, status)
SELECT 'PS2', 400, 'A Venda'
WHERE (SELECT COUNT(*) FROM produtos) = 3;
