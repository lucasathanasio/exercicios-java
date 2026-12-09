# Prova 2 – Java

## Saiba que

Na computação, entende-se que uma **PILHA DUPLA** (ou Two-Stack Array) é uma estrutura de dados onde duas pilhas independentes compartilham o mesmo vetor físico, otimizando o uso da memória. A primeira pilha (**Pilha 1**) cresce a partir da posição inicial do vetor para a direita. A segunda pilha (**Pilha 2**) cresce a partir da última posição do vetor para a esquerda.

---

## Primeiramente, pede-se

Programe uma **INTERFACE GENÉRICA** chamada `PadraoDeDuasPilhas` com os seguintes métodos:

1. Um método público e não estático chamado `empilhe1` que, recebendo como parâmetro um valor, dobra o tamanho físico do vetor, caso as duas pilhas se encontrem (vetor cheio), e trata de armazenar na **Pilha 1** o valor recebido como parâmetro;

2. Um método público e não estático chamado `empilhe2` que, recebendo como parâmetro um valor, dobra o tamanho físico do vetor, caso as duas pilhas se encontrem (vetor cheio), e trata de armazenar na **Pilha 2** o valor recebido como parâmetro;

3. Um método público e não estático chamado `getTopo1` que, sem receber parâmetros, retorna o valor do topo da **Pilha 1 SEM RETIRÁ-LO** da pilha;

4. Um método público e não estático chamado `getTopo2` que, sem receber parâmetros, retorna o valor do topo da **Pilha 2 SEM RETIRÁ-LO** da pilha;

5. Um método público e não estático chamado `desempilhe1` que, sem receber parâmetros e sem nada retornar, remove da **Pilha 1** o valor do seu topo e reduz pela metade o tamanho do vetor, caso a ocupação total somada das duas pilhas seja de 25% ou menos, a menos que a redução faça o vetor ficar com um tamanho menor do que seu tamanho inicial;

6. Um método público e não estático chamado `desempilhe2` que, sem receber parâmetros e sem nada retornar, remove da **Pilha 2** o valor do seu topo e reduz pela metade o tamanho do vetor, caso a ocupação total somada das duas pilhas seja de 25% ou menos, a menos que a redução faça o vetor ficar com um tamanho menor do que seu tamanho inicial.

---

SUPONDO IMPLEMENTADA uma **CLASSE GENÉRICA** chamada `DuasPilhas` que herda da interface `PadraoDeDuasPilhas`, com os seguintes atributos:

1. Um atributo `protected` que é um vetor que guarda elementos do tipo que parametriza a classe genérica chamado **elemento** para guardar os elementos que forem armazenados em ambas as pilhas;

2. Um atributo `protected` do tipo int chamado `topo1`, inicialmente valendo -1, que avança para a direita sempre que algo for empilhado na Pilha 1; e

3. Um atributo `protected` do tipo int chamado `topo2`, inicialmente valendo o tamanho do vetor (ex: elemento.length), que avança para a esquerda sempre que algo for empilhado na Pilha 2;

#### Métodos já implementados

Além dos atributos acima mencionados, SUPONHA TAMBÉM IMPLEMENTADA na classe `DuasPilhas` os seguintes métodos:

1. Um construtor público que, recebendo como parâmetro um número inteiro indicando o tamanho inicial do vetor, dimensione apropriadamente o vetor usado para armazenar seus elementos e inicialize `topo1` e `topo2`;

2. Os métodos públicos `toString`, `equals`, `hashCode`, `clone` e construtor de cópia.

---

## Pede-se agora

Implemente uma **CLASSE GENÉRICA** chamada `DuasPilhasConsultavel` que herda da classe genérica `DuasPilhas` e que implementa os seguintes métodos:

1. Um método público e não estático chamado `getQuantidade1` que, sem receber parâmetro, retorna a quantidade de valores armazenados na **Pilha 1**;

2. Um método público e não estático chamado `getQuantidade2` que, sem receber parâmetro, retorna a quantidade de valores armazenados na **Pilha 2**;

3. Um método público e não estático chamado `isVazia1` que, sem receber parâmetro, retorna `true` caso a **Pilha 1** esteja vazia, ou `false` caso contrário;

4. Um método público e não estático chamado `isVazia2` que, sem receber parâmetro, retorna `true` caso a **Pilha 2** esteja vazia, ou `false` caso contrário;

5. Um método público e não estático chamado `isCheia` que, sem receber parâmetro, retorna `true` caso o vetor esteja totalmente cheio, ou `false` caso contrário;

6. Dos métodos `toString`, `equals`, `hashCode`, `clone` e construtor de cópia, aqueles que for necessário reimplementar.

### Observações

- Todos os métodos acima listados devem lançar exceções em caso de erro nos parâmetros ou no caso de erro na realização da tarefa que cada um deles se propõe a realizar.
- Pode-se considerar implementada e utilizar livremente a classe `Clonador`. Também podem considerar implementado.
