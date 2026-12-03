# Sistema de Leilões — LeiloesTDSat

## Sobre o projeto

Projeto acadêmico desenvolvido em Java para representar um sistema simples de leilões. O projeto contém telas gráficas para cadastro e consulta de produtos, classes de transferência de dados e acesso a banco de dados.

## Funcionalidades implementadas — Atividade 2

* A tela `cadastroVIEW` e a tela principal de inicializacao do sistema.
* Cadastro de produtos com nome e valor, definindo automaticamente o status como **A Venda**.
* Validacao dos campos obrigatorios e do valor inteiro nao negativo.
* Gravacao dos produtos na tabela `produtos` do banco `uc11` por JDBC e `PreparedStatement`.
* Mensagem de confirmacao quando o cadastro e realizado ou mensagem de erro quando ocorre falha.
* Limpeza dos campos apos o cadastro bem-sucedido.
* Listagem dos produtos cadastrados na tabela da tela `listagemVIEW`, com ID, Nome, Valor e Status.
* Tratamento e exibicao de erros durante a consulta ao banco.

A operacao de venda e a consulta de vendas continuam fora do escopo desta etapa, pois nao foram solicitadas na Atividade 2.

## Tecnologias e ferramentas

* Java
* Swing (interface gráfica)
* JDBC
* MySQL/MariaDB
* Apache NetBeans (estrutura de projeto Ant)
* MySQL Connector/J (bibliotecas incluídas na pasta `lib`)

## Banco de dados

O script `database/uc11.sql` cria a tabela `produtos` no banco `uc11`, com os campos:

* `id`: identificador numérico, chave primária e auto incremento;
* `nome`: nome do produto;
* `valor`: valor inteiro;
* `status`: situação do produto.

O script inclui quatro registros de exemplo. O dump foi gerado em MariaDB 10.4.24.

## Configuração local

1. Instale Java JDK e Apache NetBeans.
2. Instale MySQL ou MariaDB.
3. Crie/importe o banco executando `database/uc11.sql` no servidor. O dump define a tabela, mas não contém `CREATE DATABASE`; crie o banco `uc11` antes de importar.
4. Confira a conexão em `src/conectaDAO.java`. A configuração fornecida usa `jdbc:mysql://localhost/uc11`, usuário `root` e senha vazia. Ajuste conforme o ambiente local.
5. Abra a pasta do projeto no NetBeans e configure a biblioteca MySQL Connector/J se necessário.

## Estrutura principal

* `src/`: classes Java e telas Swing.
* `lib/`: bibliotecas JDBC MySQL.
* `nbproject/`: configurações do projeto NetBeans.
* `build/`: arquivos compilados presentes no pacote original.
* `database/uc11.sql`: script de estrutura e dados do banco.


## Versionamento

Projeto versionado utilizando Git e GitHub. Na Atividade 2, as implementacoes de cadastro, listagem e definicao da tela inicial foram registradas em commits separados.

