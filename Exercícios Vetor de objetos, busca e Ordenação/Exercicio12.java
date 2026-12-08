public class Exercicio12 {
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
        Livro[] livros = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.90),
            new Livro("Java: Como Programar", "Deitel", 289.00),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.90),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 42.50),
            new Livro("Lógica de Programação", "Forbellone", 89.90)
        };

        int contador = 0;
        for (Livro livro : livros) {
            if (livro.getPreco() > 50.0) {
                contador++;
            }
        }

        System.out.println("Livros acima de R$ 50,00: " + contador);
    }
}