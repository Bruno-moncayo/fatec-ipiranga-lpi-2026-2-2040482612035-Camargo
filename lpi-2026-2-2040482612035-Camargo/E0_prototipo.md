===========================================================================
fluxo sistema

menu > estoque
menu > estoque > cadastrar novo produto > (valida entradas) > confirmar > (sistema salva informações em um txt) > estoque
menu > estoque > atualizar produto existente (entrada) > estoque
menu > estoque > registrar saída > estoque
menu > estoque > procurar produto (código) > estoque
menu > estoque > alternar ordem de preço > estoque
menu > estoque > 0. voltar > menu

menu > matriz de movimentação mensal
menu > matriz de movimentação mensal > 0. voltar > menu

menu > relatório de estoque baixo
menu > relatório de estoque baixo > 0. voltar > menu

menu > salvar dados em arquivo > menu

menu > 0. sair > fim


===========================================================================
menu

O que deseja acessar?

1. estoque
2. matriz de movimentação mensal
3. relatorio de estoque
0. sair

---------------------------------------------------------------------------

caso uma opção alem dessas (0-3) seja escolhida o sistema vai exibir a mensagem "opção invalida" e vai mostrar a mesma tela novamente

===========================================================================
estoque (gerenciamento)

nome                 |qtd.          |min.         |preço          |categoria            |cd.    |alerta
produto 1            |20            |10           |49,99          |categoria 1          |0001   |
produto 2            |30            |20           |44,99          |categoria 2          |0002   |
produto 3            |4             |10           |39,99          |categoria 3          |0003   |[!]
produto 4            |10            |5            |34,99          |categoria 4          |0004   |
produto 5            |17            |15           |29,99          |categoria 5          |0005   |
produto 6            |23            |10           |24,99          |categoria 6          |0006   |
produto 7            |46            |25           |19,99          |categoria 7          |0007   |
produto 8            |54            |30           |14,99          |categoria 8          |0008   |
produto 9            |9             |15           |9,99           |categoria 9          |0009   |[!]
produto 10           |21            |20           |4,99           |categoria 10         |0010   |

|pagina 1 de 1|

valor total do estoque: 5.867,66
produtos abaixo do estoque minimo: 2 [!]

1. cadastrar um novo produto
2. atualizar produto existente
3. registrar saida de produto
4. procurar produto (codigo)
5. alternar ordem de preço (menor -> maior)
0. sair

---------------------------------------------------------------------------

produtos abaixo da quantidade minima vai receber o simbolo [!] na parte alerta
o valor total é a quantidade x preço (de todos produtos, e não só o da pagina)
a tela só vai mostrar 10 produtos por pagina
opção 5 apenas altera a ordenação do estoque com base no preço unitario
caso uma opção alem dessas (0-3) seja escolhida o sistema vai exibir a mensagem "opção invalida" e vai mostrar a mesma tela novamente

===========================================================================
simulação de cadastro de um novo produto

digite o codigo (4 digitos): 0011
digite o nome do produto: vassoura
digite a quantidade inicial no estoque: 30
digite a quantidade minima permitida no estoque: 15
digite o preço: 20,50
digite a categoria: limpeza

---------------------------------------------------------------------------

Informações do produto

codigo: 0011
nome: vassoura
quantidade inicial: 30
quantidade minima: 15
preço: 20,50
categoria: limpeza

Confirmar Cadastro? (s/n): s

produto cadastrado com sucesso!
===========================================================================
Cadastro com entradas inválidas

-- codigo
digite o codigo (4 digitos): 11
[erro] codigo deve ter 3 digitos numericos.
digite o codigo (4 digitos): 0003
[erro] codigo ja cadastrado (produto 3).
digite o codigo (4 digitos): 0011

-- nome do produto
digite o nome do produto:
[erro] nome nao pode ser vazio.
digite o nome do produto: vassoura

-- quantidade inicial
digite a quantidade inicial no estoque: -5
[erro] quantidade deve ser um numero inteiro entre 0 e 9999
digite a quantidade inicial no estoque: abc
[erro] quantidade deve ser um numero inteiro entre 0 e 9999
digite a quantidade inicial no estoque: 30

-- quantidade minima
digite a quantidade minima no estoque: -5
[erro] quantidade deve ser um numero inteiro entre 0 e 9999
digite a quantidade minima no estoque: abc
[erro] quantidade deve ser um numero inteiro entre 0 e 9999
digite a quantidade minima no estoque: 15

--preço
digite o valor do produto: -5
[erro] o preço do produto deve ser maior que 0
digite o valor do produto: abc
[erro] o preço do produto deve ser maior que 0
digite o valor do produto: 10,5
===========================================================================
adicionar produto ja existente (entrada)

digite o codigo do produto: 102030093
[erro] codigo inexistente no sistema
digite o codigo do produto: 0011

produto 3 | qtd. atual: 4 | min.: 10

digite a quantidade a adicionar: 20
digite o mes da movimentacao (1-12): 10

estoque atualizado: produto 3 agora tem 24 unidades.
===========================================================================
registrar saida de produto

digite o codigo do produto: 009

produto 9 | qtd. atual: 9 | min.: 15

digite a quantidade a retirar: 12
[erro] saida maior que o estoque atual (9). operacao cancelada.

digite a quantidade a retirar: 4
digite o mes da movimentacao (1-12): 10

estoque atualizado: produto 9 agora tem 5 unidades.
[!] produto 9 esta abaixo do estoque minimo (min.: 15).

===========================================================================
matriz de movimentação mensal

cd. |produto       jan   fev   mar   abr   mai   jun   jul   ago   set   out   nov   dez  total
001 |produto 1     +10    -5   +20    -8    -6   +12    -9    -7   +15   -12     0     0    +10
002 |produto 2     +20    -4    -6   +15    -9    -8   +10    -7    -5   +14     0     0    +20
003 |produto 3      +8    -3    -5   +12    -6    -4    +9    -7    -8    +8     0     0     +4
004 |produto 4     +15    -6    -4    -5   +10    -7    -3    +8    -4    -6     0     0     -2
005 |produto 5     +12    -3    -2    +9    -4    -5    +6    -3    -2    +4     0     0    +12
006 |produto 6      +5    -2   +10    -3    -4    -2    +8    -5    -3    +6     0     0    +10
007 |produto 7     +30    -8    -6    -9   +20    -7    -5    -4   +10    -9     0     0    +12
008 |produto 8     +40   -10    -8    -6   +15    -9    -7    -5   +20   -10     0     0    +20
009 |produto 9      +6    -2    -1    -3    +5    -2    -4    -1    +2    -3     0     0     -3
010 |produto 10    +10    -4    -3    +8    -2    -3    -5    +6    -4    +2     0     0     +5
------------------------------------------------------------------------------------------------
    total mes     +156   -47    -5   +10   +19   -35     0   -25   +21    -6     0     0

0. voltar
===========================================================================
relatorio de estoque baixo

nome                |qtd. atual  |qtd. minima |falta     |cd.
produto 3           |4           |10          |6         |003
produto 9           |9           |15          |6         |009

total de produtos abaixo do minimo: 2

0. voltar

---------------------------------------------------------------------------

quando não houver produtos abaixo do minimo o sistema vai mostrar a mensagem "Tudo em ordem, nenhum produto abaixo do minimo"

===========================================================================
REGRAS DE VALIDAÇÃO

CÓDIGO

---------------------------------------------------------------------------
Texto tendo obrigatoriamente 4 numeros (0000-9999) não podendo se repetir caso tente cadastrar o mesmo codigo a mensagem exibida sera: "[erro] codigo ja cadastrado no sistema"


NOME
---------------------------------------------------------------------------
não pode ser vazio e deve ter entre 2 e 20 caracteres, caso o nome seja repetido o sistema vai mostrar a mensagem "[erro] nome já cadastrado"


Quantidade (inicial, entrada ou saída)
---------------------------------------------------------------------------
deve ser um numero inteiro maior que 0 (entre 1-99999), texto não numerico é rejeitado, exibindo a mensagem: "[erro] entrada invalida" e pedindo o codigo novamente


Saída de estoque
---------------------------------------------------------------------------
o numero deve ser inteiro (entre 0-9999) e não pode ser maior que a quantidade no estoque, caso a entrada seja invalida o sistema vai mostrar a mensagem "[erro] entrada invalida"


Quantidade mínima
---------------------------------------------------------------------------
o numero deve ser inteiro entre 0 e 9999, caso não esteja dentro desses limites o sistema vai exibir a mensagem: "[erro] quantidade minima invalida"


Preço
---------------------------------------------------------------------------
o numero deve ser maior que 0, com no máximo 2 casas decimais aceitando ponto ou virgula como separador, caso a entrada seja menor que 0 o sistema vai mostrar a mensagem: "[erro] valor não pode ser menor que 0"


Categoria
---------------------------------------------------------------------------
não pode ser vazia e pode ter entre 3 e 15 letras, caso a entrada seja invalida o sistema vai mostrar a mensagem: "[erro] entrada invalida"


outros
---------------------------------------------------------------------------
MES - deve ser ser um numero inteiro entre 1-12

confirmação - aceita apenas S OU N (ignorando maiuscula ou minuscula), outras entradas como "g" serão ignoradas

Busca por codigo - mesma validação de formato do codigo aceitando numeros entre 0000-9999, caso não exista: produto nao encontrado.

