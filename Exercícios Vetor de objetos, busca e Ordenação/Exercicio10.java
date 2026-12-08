import java.util.Locale;
import java.util.Scanner;

public class Exercicio10 {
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

        public void removerEstoque(int qtd) {
            if (qtd <= 0) {
                System.out.println("Quantidade inválida.");
                return;
            }
            if (qtd > this.quantidade) {
                System.out.println("Estoque insuficiente.");
                return;
            }
            this.quantidade -= qtd;
        }

        public void exibir() {
            System.out.printf("%s | R$ %.2f | %d un.%n", nome, preco, quantidade);
        }
    }

    static int buscarProduto(Produto[] produtos, String nome) {
        for (int i = 0; i < produtos.length; i++) {
            if (produtos[i].getNome().equals(nome)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Locale.setDefault(new Locale("pt", "BR"));
        Scanner sc = new Scanner(System.in);

        Produto[] produtos = {
            new Produto("Caneta", 2.50, 40),
            new Produto("Caderno", 18.90, 7),
            new Produto("Borracha", 1.20, 15),
            new Produto("Lápis", 1.50, 30)
        };

        String nomeBusca = sc.nextLine();
        int qtdRemover = sc.nextInt();

        int pos = buscarProduto(produtos, nomeBusca);
        if (pos != -1) {
            produtos[pos].removerEstoque(qtdRemover);
            produtos[pos].exibir();
        } else {
            System.out.println("Produto não encontrado.");
        }

        sc.close();
    }
}