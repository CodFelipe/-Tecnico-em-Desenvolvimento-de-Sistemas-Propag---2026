import java.util.Locale;

public class Exercicio03 {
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

        public String getAutor() {
            return autor;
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

        double total = 0.0;
        for (Livro livro : livros) {
            total += livro.getPreco();
        }

        double media = total / livros.length;

        System.out.printf("Total: R$ %.2f%n", total);
        System.out.printf("Preço médio: R$ %.2f%n", media);
    }
}