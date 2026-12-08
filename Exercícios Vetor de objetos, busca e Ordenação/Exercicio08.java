import java.util.Locale;

public class Exercicio08 {
    static class Livro {
        private String titulo;
        private String autor;
        private double preco;

        public Livro(String titulo, String autor, double preco) {
            this.titulo = titulo;
            this.autor = autor;
            this.preco = preco;
        }

        public String getTitulo() {
            return titulo;
        }

        public double getPreco() {
            return preco;
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(new Locale("pt", "BR"));

        Livro[] livros = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.90),
            new Livro("Java: Como Programar", "Deitel", 289.00),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.90),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 42.50),
            new Livro("Lógica de Programação", "Forbellone", 89.90)
        };

        for (int i = 0; i < livros.length - 1; i++) {
            for (int j = 0; j < livros.length - 1 - i; j++) {
                if (livros[j].getPreco() > livros[j + 1].getPreco()) {
                    Livro temp = livros[j];
                    livros[j] = livros[j + 1];
                    livros[j + 1] = temp;
                }
            }
        }

        for (Livro livro : livros) {
            System.out.printf("%s | R$ %.2f%n", livro.getTitulo(), livro.getPreco());
        }
    }
}