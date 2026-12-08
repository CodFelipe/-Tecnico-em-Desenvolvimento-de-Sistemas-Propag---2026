import java.util.Locale;

public class Exercicio06 {
    static class Funcionario {
        private String nome;
        private double salario;

        public Funcionario(String nome, double salario) {
            this.nome = nome;
            this.salario = salario;
        }

        public String getNome() {
            return nome;
        }

        public double getSalario() {
            return salario;
        }

        public void aumentarSalario(double percentual) {
            if (percentual <= 0 || percentual > 30) {
                System.out.println("Percentual inválido.");
                return;
            }
            this.salario += this.salario * (percentual / 100.0);
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(new Locale("pt", "BR"));

        Funcionario[] funcionarios = {
            new Funcionario("Ricardo", 2500.00),
            new Funcionario("Tereza", 3200.00),
            new Funcionario("Josué", 4100.00),
            new Funcionario("Marlene", 1800.00)
        };

        double[] salariosAntes = new double[funcionarios.length];
        for (int i = 0; i < funcionarios.length; i++) {
            salariosAntes[i] = funcionarios[i].getSalario();
        }

        funcionarios[0].aumentarSalario(40.0);

        for (int i = 0; i < funcionarios.length; i++) {
            funcionarios[i].aumentarSalario(10.0);
            System.out.printf("%s | R$ %.2f -> R$ %.2f%n",
                funcionarios[i].getNome(),
                salariosAntes[i],
                funcionarios[i].getSalario()
            );
        }
    }
}