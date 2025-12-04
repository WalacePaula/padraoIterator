import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GerenciadorBibliotecaTest {

    @Test
    void deveContarLivrosDisponiveis() {
        Biblioteca biblioteca = new Biblioteca(
                new Livro("Livro A", "Autor 1", false),  // Disponível
                new Livro("Livro B", "Autor 2", true),   // Emprestado
                new Livro("Livro C", "Autor 3", false),  // Disponível
                new Livro("Livro D", "Autor 4", true),   // Emprestado
                new Livro("Livro E", "Autor 5", false)   // Disponível
        );

        assertEquals(3, GerenciadorBiblioteca.contarLivrosDisponiveis(biblioteca));
    }

    @Test
    void deveContarLivrosDisponiveisNenhum() {
        Biblioteca biblioteca = new Biblioteca(
                new Livro("Livro F", "Autor 6", true),
                new Livro("Livro G", "Autor 7", true)
        );

        assertEquals(0, GerenciadorBiblioteca.contarLivrosDisponiveis(biblioteca));
    }

    @Test
    void deveContarTotalLivros() {
        Biblioteca biblioteca = new Biblioteca(
                new Livro("Livro H", "Autor 8", false),
                new Livro("Livro I", "Autor 9", true),
                new Livro("Livro J", "Autor 10", false),
                new Livro("Livro K", "Autor 11", true)
        );

        assertEquals(4, GerenciadorBiblioteca.contarTotalLivros(biblioteca));
    }

    @Test
    void deveContarTotalLivrosVazio() {
        Biblioteca biblioteca = new Biblioteca();

        assertEquals(0, GerenciadorBiblioteca.contarTotalLivros(biblioteca));
    }
}