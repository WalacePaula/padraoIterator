# Padrão Iterator - Sistema de biblioteca
Este projeto demonstra a implementação do Padrão de Projeto Comportamental Iterator em Java, aplicado ao contexto de um sistema simplificado de gerenciamento de Biblioteca.
O propósito essencial do Padrão Iterator é fornecer uma maneira de acessar os elementos de um objeto agregado (a coleção) sequencialmente sem expor a sua representação interna (ou seja, se é um ArrayList, um LinkedList, etc.), promovendo o desacoplamento e uma forma uniforme de percorrer coleções.

## Estrutura
O projeto é estruturado em classes com papéis bem definidos que refletem o padrão. 
- **Livro:** representa o elemento individual da coleção, a entidade a ser percorrida, e armazena informações básicas como título, autor e um status booleano (isEmprestado) que indica se o livro está disponível.
- **Biblioteca:** é o componente Agregado Concreto. Ela gerencia a coleção interna de objetos Livro e implementa a interface Iterable<Livro>. Essa implementação é crucial, pois obriga a classe a fornecer o método iterator(), que, por sua vez, retorna o objeto Iterator da coleção subjacente, tornando a Biblioteca iterável.
- **GerenciadorBiblioteca:** atua como o Cliente do padrão. Ela é responsável por utilizar a funcionalidade de iteração para realizar operações sobre a coleção de livros. O método contarLivrosDisponiveis demonstra o uso do Iterator de forma implícita, aproveitando o enhanced for-loop do Java `(for (Livro livro : biblioteca))`, que internamente chama o método `iterator()` da Biblioteca. Já o método `contarTotalLivros()` ilustra o uso do Iterator de forma explícita, manipulando diretamente os métodos `iterator()`, `hasNext()` e `next()` para percorrer e contar todos os elementos da coleção. 

## Diagrama de Classes
![Diagrama de Classes](PadraoIterator.png)
