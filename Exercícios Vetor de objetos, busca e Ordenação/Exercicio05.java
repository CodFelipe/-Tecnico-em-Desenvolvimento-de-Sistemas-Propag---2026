public class Exercicio05 {
    static class Aluno {
        private String nome;
        private double nota1;
        private double nota2;

        public Aluno(String nome, double nota1, double nota2) {
            this.nome = nome;
            this.nota1 = nota1;
            this.nota2 = nota2;
        }

        public String getNome() {
            return nome;
        }

        public double calcularMedia() {
            return (nota1 + nota2) / 2.0;
        }
    }

    static int buscarPorNome(Aluno[] alunos, String nome) {
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i].getNome().equals(nome)) {
                return i;
            }
        }
        return -1;
    }

    static void exibirResultadoBusca(Aluno[] alunos, String nome) {
        int pos = buscarPorNome(alunos, nome);
        if (pos != -1) {
            System.out.println(alunos[pos].getNome() + " | média: " + alunos[pos].calcularMedia());
        } else {
            System.out.println(nome + ": aluno não encontrado.");
        }
    }

    public static void main(String[] args) {
        Aluno[] alunos = {
            new Aluno("Luiz", 8.0, 9.0),
            new Aluno("Patrícia", 5.0, 6.0),
            new Aluno("Severino", 7.0, 7.5),
            new Aluno("Jackson", 9.5, 8.5)
        };

        exibirResultadoBusca(alunos, "Severino");
        exibirResultadoBusca(alunos, "Fernanda");
    }
}