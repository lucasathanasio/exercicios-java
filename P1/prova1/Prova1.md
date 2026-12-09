# Prova 1 – Java

## Saiba que

- Um investimento é identificado por um código inteiro único, possui uma descrição, um objeto da classe `Data`, desenvolvida em aula, que representa a data de abertura do investimento, um valor atualmente aplicado e uma taxa mensal de rendimento, expressa em porcentagem.

- O valor atualmente aplicado nunca pode ser negativo.
- O método `aplicar` aumenta o valor atualmente aplicado.
- O método `resgatar` diminui o valor atualmente aplicado, desde que haja saldo suficiente.
- O rendimento de um mês é calculado aplicando-se a taxa mensal sobre o valor atualmente aplicado.
- Para simplificar a questão, considere juros compostos ao calcular uma projeção para vários meses.
- Quaisquer eventuais erros detectados por qualquer um dos métodos devem ser sinalizados com o lançamento de exceções.

---

## Pede-se

### a) Estruturas internas [2,0 pontos]

Declare as estruturas internas necessárias para representar instâncias da classe `Investimento`.

### b) Construtor [2,0 pontos]

Implemente um construtor que, recebendo os seguintes parâmetros, inicializa a instância:

- Código;
- Descrição;
- Valor inicialmente aplicado;
- Taxa mensal.

### c) Método `aplicar` [2,0 pontos]

Implemente um método chamado `aplicar`, que:

- Recebe um valor;
- Aumenta o valor atualmente aplicado;
- Exige que o valor recebido seja positivo.

### d) Método `resgatar` [2,0 pontos]

Implemente um método chamado `resgatar`, que:

- Recebe um valor;
- Diminui o valor atualmente aplicado;
- Deve impedir um resgate superior ao valor disponível.

### e) Método `getValorProjetado` [2,0 pontos]

Implemente um método chamado `getValorProjetado`, que:

- Recebe a quantidade de meses;
- Retorna o valor que o investimento teria ao final desse período;
- Considera a taxa mensal informada;
- Utiliza juros compostos.

### f) Métodos adicionais [avaliação com desconto]

De acordo com seu julgamento sobre a necessidade e a aplicabilidade, implemente os seguintes métodos:

- `toString`
- `equals`
- `hashCode`
- `compareTo`
- `clone`
- Construtor de cópia (auxiliar do método `clone`).

**Critério de avaliação**:

Será descontado **1,5 ponto por método** nas seguintes situações:

- Método implementado sem necessidade e aplicabilidade;
- Método não implementado quando houver necessidade e aplicabilidade;
- Método implementado incorretamente;
- Método implementado fora do padrão ensinado em aula, quando houver necessidade e aplicabilidade.
