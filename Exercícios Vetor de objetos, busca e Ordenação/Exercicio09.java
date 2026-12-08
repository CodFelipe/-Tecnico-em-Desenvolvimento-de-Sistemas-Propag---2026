public class Exercicio09 {
    static class Produto {
        private String nome;
        private double preco;
        private int quantidade;

        public Produto(String nome, double preco, int quantidade) {
            this.nome = nome;
            this.preco = preco;
            this.quantidade = quantidade;
        }

        public String getNome() {
            return nome;
        }

        public int getQuantidade() {
            return quantidade;
        }
    }

    public static void main(String[] args) {
        Produto[] produtos = {
            new Produto("Caneta", 2.50, 40),
            new Produto("Caderno", 18.90, 7),
            new Produto("Borracha", 1.20, 15),
            new Produto("Lápis", 1.50, 30)
        };

        int totalUnidades = 0;
        Produto maiorEstoque = produtos[0];

        for (Produto produto : produtos) {
            totalUnidades += produto.getQuantidade();
            if (produto.getQuantidade() > maiorEstoque.getQuantidade()) {
                maiorEstoque = produto;
            }
        }

        double media = (double) totalUnidades / produtos.length;

        System.out.println("Total de unidades: " + totalUnidades);
        System.out.println("Média por produto: " + media);
        System.out.println("Maior estoque: " + maiorEstoque.getNome() + " (" + maiorEstoque.getQuantidade() + " un.)");
    }
}