Sabendo que na computação entende-se que PILHA é uma estrutura de dados capaz de armazenar e recuperar dados segundo a disciplina LIFO (last in, first out).

1. PRIMEIRAMENTE, PEDE-SE:

Programe uma interface genérica chamada PadraoDePilha com os seguintes métodos:

- Um método público e não estático chamado empilhe que, recebendo como parâmetro um valor, dobra o tamanho físico do vetor, caso esteja cheio, e trata de armazenar na pilha o valor recebido como parâmetro;
- Um método público e não estático chamado getTopo que, sem receber parâmetros, retorna o último valor armazenado na pilha SEM RETIRÁ-LO da pilha;
- Um método público e não estático chamado desempilhe que, sem receber parâmetros e sem nada retornar, remove da pilha o último valor nela armazenado e reduz pela metade o tamanho do vetor, caso esteja com ocupação de 25% ou menos, a menos que a redução faça o vetor ficar com um tamanho menor do que seu tamanho inicial.

SUPONDO IMPLEMENTADA uma CLASSE GENÉRICA chamada Pilha que implementa a interface PadraoDePilha, com os seguintes atributos:

1- Um atributo protected que é um vetor que guarda elementos do tipo que parametriza a classe genérica, chamado elemento, para guardar os elementos que forem armazenados na pilha; e
2- Um atributo protected do tipo int chamado ultimo, inicialmente valendo -1, que aumenta sempre que algo for guardado na pilha e diminui sempre que algo for removido dela.

Além dos atributos acima, SUPONHA TAMBÉM IMPLEMENTADOS na classe Pilha os seguintes métodos:

1- Um construtor público que, recebendo como parâmetro um número inteiro indicando o tamanho inicial que se deseja que a pilha tenha, dimensione apropriadamente o vetor usado para armazenar seus elementos;
2- Os métodos públicos empilhe, getTopo e desempilhe, conforme descritos na interface;
3- Os métodos públicos toString, equals, hashCode, clone e construtor de cópia.

2. PEDE-SE AGORA:

Implemente uma classe genérica chamada PilhaComMaior que herda da classe genérica Pilha e que, além do que herda, deve permitir consultar o maior valor atualmente armazenado na pilha sem percorrer a pilha a cada consulta. Os valores guardados nela devem obrigatoriamente ser de um tipo que saiba se comparar com outros de seu próprio tipo (ou seja, que implemente a interface Comparable). Ela deve implementar os seguintes métodos:

1- Um construtor público que, recebendo como parâmetro um número inteiro indicando o tamanho inicial da pilha, inicia apropriadamente a instância;
2- Um método público e não estático chamado empilhe que, recebendo como parâmetro um valor, armazena-o na pilha como a classe pai já faz, mas mantendo atualizado o maior valor armazenado;
3- Um método público e não estático chamado desempilhe que, sem receber parâmetros e sem nada retornar, remove o último valor da pilha como a classe pai já faz, mas mantendo atualizado o maior valor armazenado (lembre-se de que o valor removido pode ter sido justamente o maior);
4- Um método público e não estático chamado getMaior que, sem receber parâmetro, retorna o maior valor atualmente armazenado na pilha, SEM RETIRÁ-LO da pilha;
5- Um método público e não estático chamado getMenor que, sem receber parâmetro, retorna o menor valor atualmente armazenado na pilha, SEM RETIRÁ-LO da pilha, calculando-o no momento da chamada, isto é, sem manter nenhum atributo para isso;
6- Um método público e não estático chamado contem que, recebendo como parâmetro um valor, retorna true, caso esse valor esteja armazenado na pilha, ou false, caso contrário;
7- Um método público e não estático chamado getQuantidade que, sem receber parâmetro, retorna a quantidade de valores atualmente armazenados na pilha;
8- Um método público e não estático chamado isVazia que, sem receber parâmetro, retorna true, caso a pilha esteja vazia, ou false, caso a pilha não esteja vazia;
9- Dos métodos toString, equals, hashCode, clone e construtor de cópia, aqueles que for necessário reimplementar.

Todos os métodos acima listados devem lançar exceções no caso de erro nos parâmetros ou no caso de erro na realização da tarefa que cada um deles se propõe realizar.

Podem considerar implementada e usar livremente a classe Clonador.
