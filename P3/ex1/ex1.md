# Treino de Prova 2 – Java

## Saiba que

Na computação, entende-se que um **DEQUE** (_double-ended queue_, ou fila de duas pontas) é uma estrutura de dados que permite inserir e remover valores tanto no **início** quanto no **fim** da estrutura.

Neste exercício, o deque é armazenado em um vetor, e o primeiro valor do deque fica sempre na posição **0** do vetor. Os demais valores ocupam as posições seguintes, sem buracos, até a posição indicada por `ultimo`.

---

## Primeiramente, pede-se

Programe uma **INTERFACE GENÉRICA** chamada `PadraoDeDeque` com os seguintes métodos:

1. Um método público e não estático chamado `insiraNoFim` que, recebendo como parâmetro um valor, dobra o tamanho físico do vetor, caso ele esteja cheio, e trata de armazenar no **fim** do deque o valor recebido como parâmetro;

2. Um método público e não estático chamado `insiraNoInicio` que, recebendo como parâmetro um valor, dobra o tamanho físico do vetor, caso ele esteja cheio, desloca uma posição para a direita todos os valores já armazenados, e trata de armazenar no **início** do deque o valor recebido como parâmetro;

3. Um método público e não estático chamado `getInicio` que, sem receber parâmetros, retorna o primeiro valor do deque **SEM RETIRÁ-LO** do deque;

4. Um método público e não estático chamado `getFim` que, sem receber parâmetros, retorna o último valor do deque **SEM RETIRÁ-LO** do deque;

5. Um método público e não estático chamado `removaDoInicio` que, sem receber parâmetros e sem nada retornar, remove o primeiro valor do deque, desloca uma posição para a esquerda os valores restantes e reduz pela metade o tamanho do vetor, caso a ocupação seja de **25% ou menos**, a menos que a redução faça o vetor ficar com um tamanho menor do que seu tamanho inicial;

6. Um método público e não estático chamado `removaDoFim` que, sem receber parâmetros e sem nada retornar, remove o último valor do deque e reduz pela metade o tamanho do vetor, caso a ocupação seja de **25% ou menos**, a menos que a redução faça o vetor ficar com um tamanho menor do que seu tamanho inicial.

---

## Supondo implementada uma classe genérica

**SUPONDO IMPLEMENTADA** uma **CLASSE GENÉRICA** chamada `Deque` que herda da interface `PadraoDeDeque`, com os seguintes atributos:

1. Um atributo `protected` que é um vetor que guarda elementos do tipo que parametriza a classe genérica chamado **`elemento`** para guardar os elementos que forem armazenados no deque;

2. Um atributo `protected` do tipo `int` chamado `ultimo`, inicialmente valendo `-1`, que aumenta sempre que algo for inserido no deque e que diminui sempre que algo for removido do deque.

### Métodos já implementados

Além dos atributos acima mencionados, **SUPONHA TAMBÉM IMPLEMENTADA** na classe `Deque` os seguintes métodos:

1. Um construtor público que, recebendo como parâmetro um número inteiro indicando o tamanho inicial do vetor, dimensione apropriadamente o vetor usado para armazenar seus elementos e inicialize `ultimo`;

2. Os métodos públicos `toString`, `equals`, `hashCode`, `clone` e construtor de cópia.

---

## Pede-se agora

Implemente uma **CLASSE GENÉRICA** chamada `DequeConsultavel` que herda da classe genérica `Deque` e que, além de guardar um **nome** (`String`) que identifica o deque, implementa os seguintes métodos:

1. Um construtor público que, recebendo como parâmetros o tamanho inicial do vetor e o nome do deque, inicializa apropriadamente a instância. O nome não pode ser nulo nem vazio;

2. Um método público e não estático chamado `getNome` que, sem receber parâmetro, retorna o nome do deque;

3. Um método público e não estático chamado `getQuantidade` que, sem receber parâmetro, retorna a quantidade de valores armazenados no deque;

4. Um método público e não estático chamado `isVazia` que, sem receber parâmetro, retorna `true` caso o deque esteja vazio, ou `false` caso contrário;

5. Um método público e não estático chamado `isCheia` que, sem receber parâmetro, retorna `true` caso o vetor esteja totalmente cheio, ou `false` caso contrário;

6. Um método público e não estático chamado `getPercentualOcupacao` que, sem receber parâmetro, retorna, como um número real entre `0` e `100`, o percentual do vetor que está ocupado;

7. Dos métodos `toString`, `equals`, `hashCode`, `clone` e construtor de cópia, aqueles que for necessário reimplementar.

### Observações

- Todos os métodos acima listados devem lançar exceções em caso de erro nos parâmetros ou no caso de erro na realização da tarefa que cada um deles se propõe a realizar.
- Pode-se considerar implementada e utilizar livremente a classe `Clonador`. Também podem considerar implementado.
