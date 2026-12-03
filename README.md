# Sistema de Leilões — LeiloesTDSat

## Sobre o projeto
Projeto acadêmico desenvolvido em Java para representar um sistema simples de leilões. O projeto contém telas gráficas para cadastro e consulta de produtos, classes de transferência de dados e acesso a banco de dados.

## Funcionalidades presentes no código
- Tela de cadastro de produtos com campos de nome e valor.
- Definição inicial do status do produto como **A Venda**.
- Tela de listagem de produtos com colunas ID, Nome, Valor e Status.
- Campo para informar o ID de um produto para a operação de venda (a operação está comentada/não implementada no código entregue).

**Observação:** no código-fonte recebido, os métodos de persistência `cadastrarProduto()` e `listarProdutos()` ainda não realizam operações no banco de dados. A operação de venda e a consulta de vendas também estão incompletas/comentadas. O README descreve o conteúdo existente, sem afirmar que essas funções estão concluídas.

## Tecnologias e ferramentas
- Java
- Swing (interface gráfica)
- JDBC
- MySQL/MariaDB
- Apache NetBeans (estrutura de projeto Ant)
- MySQL Connector/J (bibliotecas incluídas na pasta `lib`)

## Banco de dados
O script `database/uc11.sql` cria a tabela `produtos` no banco `uc11`, com os campos:
- `id`: identificador numérico, chave primária e auto incremento;
- `nome`: nome do produto;
- `valor`: valor inteiro;
- `status`: situação do produto.

O script inclui quatro registros de exemplo. O dump foi gerado em MariaDB 10.4.24.

## Configuração local
1. Instale Java JDK e Apache NetBeans.
2. Instale MySQL ou MariaDB.
3. Crie/importe o banco executando `database/uc11.sql` no servidor. O dump define a tabela, mas não contém `CREATE DATABASE`; crie o banco `uc11` antes de importar.
4. Confira a conexão em `src/conectaDAO.java`. A configuração fornecida usa `jdbc:mysql://localhost/uc11`, usuário `root` e senha vazia. Ajuste conforme o ambiente local.
5. Abra a pasta do projeto no NetBeans e configure a biblioteca MySQL Connector/J se necessário.

## Estrutura principal
- `src/`: classes Java e telas Swing.
- `lib/`: bibliotecas JDBC MySQL.
- `nbproject/`: configurações do projeto NetBeans.
- `build/`: arquivos compilados presentes no pacote original.
- `database/uc11.sql`: script de estrutura e dados do banco.

## Versionamento
Este projeto é versionado com Git. Consulte o relatório de versionamento entregue junto ao projeto para a sequência de comandos e os passos de publicação no GitHub.
