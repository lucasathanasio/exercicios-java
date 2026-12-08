Sabendo que na computação entende-se que FILA é uma estrutura de dados capaz de armazenar e recuperar dados segundo a disciplina FIFO (first in, first out).

1. PRIMEIRAMENTE, PEDE-SE:

Programe uma interface genérica chamada PadraoDeFila com os seguintes métodos:

- Um método público e não estático chamado guardeItem que, recebendo como parâmetro um valor, dobra o tamanho físico do vetor, caso esteja cheio, e trata de armazenar na fila o valor recebido como parâmetro;
- Um método público e não estático chamado getItem que, sem receber parâmetros, retorna o primeiro valor armazenado na fila SEM RETIRÁ-LO da fila;
- Um método público e não estático chamado removaItem que, sem receber parâmetros e sem nada retornar, remove da fila o primeiro valor nela armazenado e reduz pela metade o tamanho do vetor, caso esteja com ocupação de 25% ou menos, a menos que a redução faça o vetor ficar com um tamanho menor do que seu tamanho inicial;
- Um método público e não estático chamado limpe que, sem receber parâmetros e sem nada retornar, remove da fila todos os valores nela armazenados e faz o vetor voltar ao seu tamanho inicial.

SUPONDO IMPLEMENTADA uma CLASSE GENÉRICA chamada Fila que implementa a interface PadraoDeFila, com os seguintes atributos:

1. Um atributo protected que é um vetor que guarda elementos do tipo que parametriza a classe genérica, chamado elemento, para guardar os elementos que forem armazenados na fila; e
2. Um atributo protected do tipo int chamado ultimo, inicialmente valendo -1, que aumenta sempre que algo for guardado na fila e diminui sempre que algo for removido dela.

Além dos atributos acima, SUPONHA TAMBÉM IMPLEMENTADOS na classe Fila os seguintes métodos:

1- Um construtor público que, recebendo como parâmetro um número inteiro indicando o tamanho inicial que se deseja que a fila tenha, dimensione apropriadamente o vetor usado para armazenar seus elementos;
2- Os métodos públicos guardeItem, getItem, removaItem e limpe, conforme descritos na interface;
3- Os métodos públicos toString, equals, hashCode, clone e construtor de cópia.

2. PEDE-SE AGORA:

Implemente uma classe genérica chamada FilaRastreada que herda da classe genérica Fila e que, além do que herda, deve lembrar quantos valores já foram guardados nela desde sua criação (mesmo os que já foram removidos) e qual foi o último valor removido dela. Ela deve implementar os seguintes métodos:

1- Um construtor público que, recebendo como parâmetro um número inteiro indicando o tamanho inicial da fila, inicia apropriadamente a instância;
2- Um método público e não estático chamado guardeItem que, recebendo como parâmetro um valor, armazena-o na fila como a classe pai já faz, mas mantendo atualizada a contagem de valores já guardados;
3- Um método público e não estático chamado removaItem que, sem receber parâmetros e sem nada retornar, remove o primeiro valor da fila como a classe pai já faz, mas guardando uma cópia do valor removido, e não a referência original, para que ele possa ser consultado depois;
4- Um método público e não estático chamado limpe que, sem receber parâmetros e sem nada retornar, limpa a fila como a classe pai já faz, mas fazendo a fila passar a não ter nenhum último valor removido;
5- Um método público e não estático chamado getTotalGuardado que, sem receber parâmetro, retorna a quantidade de valores que já foram guardados na fila desde sua criação;
6- Um método público e não estático chamado getUltimoRemovido que, sem receber parâmetro, retorna o último valor removido da fila, ou sinaliza que ainda não houve remoção;
7- Um método público e não estático chamado getQuantidade que, sem receber parâmetro, retorna a quantidade de valores atualmente armazenados na fila;
8- Um método público e não estático chamado isVazia que, sem receber parâmetro, retorna true, caso a fila esteja vazia, ou false, caso a fila não esteja vazia;
9- Dos métodos toString, equals, hashCode, clone e construtor de cópia, aqueles que for necessário reimplementar.

Todos os métodos acima listados devem lançar exceções no caso de erro nos parâmetros ou no caso de erro na realização da tarefa que cada um deles se propõe realizar.

Podem considerar implementada e usar livremente a classe Clonador.
