import java.util.Iterator;

public class GerenciadorBiblioteca {

    public static int contarTotalLivros(Biblioteca biblioteca) {
        int quantidade = 0;

        for (Iterator<Livro> it = biblioteca.iterator(); it.hasNext(); ) {
            it.next();
            quantidade++;
        }
        return quantidade;
    }

    public static int contarLivrosDisponiveis(Biblioteca biblioteca) {
        int quantidade = 0;

        for (Livro livro : biblioteca) {
            if (!livro.isEmprestado()) {
                quantidade++;
            }
        }
        return quantidade;
    }
}