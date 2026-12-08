public class Exercicio01 {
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

        public double getNota1() {
            return nota1;
        }

        public double getNota2() {
            return nota2;
        }

        public double calcularMedia() {
            return (nota1 + nota2) / 2.0;
        }
    }

    public static void main(String[] args) {
        Aluno[] alunos = {
            new Aluno("Luiz", 8.0, 9.0),
            new Aluno("Patrícia", 5.0, 6.0),
            new Aluno("Severino", 7.0, 7.5),
            new Aluno("Jackson", 9.5, 8.5)
        };

        for (Aluno aluno : alunos) {
            System.out.println(aluno.getNome() + " | média: " + aluno.calcularMedia());
        }
    }
}