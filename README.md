# Sistema de Leiloes — LeiloesTDSat

Projeto Java Swing com persistencia JDBC em MySQL/MariaDB, desenvolvido no Apache NetBeans (projeto Ant).

## Funcionalidades
- Tela inicial de cadastro de produtos.
- Validacao de nome e valor e gravacao no banco de dados.
- Listagem de produtos com ID, nome, valor e status.
- Venda de produto pelo ID, atualizando o status de `A Venda` para `Vendido`.
- Consulta dos produtos vendidos em uma tela de historico.

## Requisitos
- JDK 18 ou superior (o projeto esta configurado com source/target 18).
- Apache NetBeans com suporte a projetos Java/Ant.
- MySQL ou MariaDB local.

## Configuracao do banco
1. Inicie o servidor MySQL/MariaDB.
2. Abra `database/uc11.sql` no MySQL Workbench ou phpMyAdmin e execute o script.
3. A conexao padrao esta em `src/conectaDAO.java`: host `localhost`, porta `3306`, banco `uc11`, usuario `root` e senha vazia. Ajuste esses dados se o seu MySQL usar outra configuracao.

## Abrir no NetBeans
1. Extraia o ZIP.
2. No NetBeans, use **File > Open Project** e selecione a pasta `LeiloesTDSat`.
3. Confira as bibliotecas em `lib` caso o NetBeans solicite resolver referencias.
4. Execute o projeto (F6). A classe principal e `cadastroVIEW`.

## Observacao sobre vendas
O banco de dados original possui uma tabela `produtos` com os campos `id`, `nome`, `valor` e `status`. Nesta implementacao, a venda e registrada alterando o status do produto para `Vendido`; a tela de historico consulta os registros com esse status. Nao ha tabela separada de transacoes nem data/valor historico de venda no esquema original.

## Atividade 3 — Vendas e versionamento

As operações de venda por ID e consulta de produtos vendidos estão implementadas em `ProdutosDAO`. A tela de listagem permite realizar a venda e a tela `vendasVIEW` apresenta o histórico dos produtos com status `Vendido`. O roteiro de validação e os detalhes desta etapa estão em [`docs/ATIVIDADE3.md`](docs/ATIVIDADE3.md).
