# Atividade 3 — Vendas e versionamento

## Projeto
LeiloesTDSat — aplicação Java Swing com persistência JDBC em MySQL/MariaDB.

## Funcionalidades contempladas
As operações de venda já estão implementadas no projeto e foram mantidas nesta etapa:

- `ProdutosDAO.venderProduto(int id)`: altera o status do produto de `A Venda` para `Vendido`, somente quando o registro ainda está disponível.
- `ProdutosDAO.listarProdutosVendidos()`: consulta os produtos cujo status é `Vendido`.
- Tela de listagem: permite informar o ID e acionar o botão **Vender**; após a operação, apresenta mensagem de confirmação e atualiza os dados exibidos.
- Tela de vendas: apresenta o histórico dos produtos vendidos e oferece atualização/retorno.
- Botão **Consultar Vendas**: abre a tela de histórico.

## Roteiro de validação manual
1. Executar o projeto e abrir a tela de listagem.
2. Conferir que a tabela apresenta ID, nome, valor e status.
3. Selecionar um produto com status `A Venda` e informar seu ID no campo de venda.
4. Acionar **Vender** e conferir a mensagem de sucesso.
5. Atualizar/observar a listagem e confirmar que o status mudou para `Vendido`.
6. Acionar **Consultar Vendas** e confirmar que o histórico exibe somente os produtos vendidos.

## Observação sobre o modelo de dados
O esquema original registra a venda pela alteração do campo `status` na tabela `produtos`. O histórico lista os registros com status `Vendido`; não existe tabela separada de transações nem data/hora de venda neste modelo.

## Versionamento
Esta documentação foi adicionada na branch `melhorias` para registrar o escopo da etapa e o roteiro de validação. Os comandos de publicação e integração da branch são:

```bash
git status
git add .
git commit -m "Documenta funcionalidades de vendas da atividade 3"
git push -u origin melhorias
```

Após o envio, abrir um Pull Request de `melhorias` para `main`, revisar e concluir o merge. Confirmar ao final que a branch principal contém as alterações.
