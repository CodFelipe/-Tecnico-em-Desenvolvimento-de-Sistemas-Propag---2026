public class Exercicio11 {
    static class ContaBancaria {
        private String titular;
        private int agencia;
        private int conta;
        private double saldo;

        public ContaBancaria(String titular, int agencia, int conta, double depositoInicial) {
            this.titular = titular;
            this.agencia = agencia;
            this.conta = conta;
            this.saldo = depositoInicial;
        }

        public String getTitular() {
            return titular;
        }

        public int getAgencia() {
            return agencia;
        }

        public int getConta() {
            return conta;
        }

        public double getSaldo() {
            return saldo;
        }

        public void depositar(double valor) {
            if (valor > 0) {
                this.saldo += valor;
            }
        }

        public boolean sacar(double valor) {
            if (valor > 0 && this.saldo >= valor) {
                this.saldo -= valor;
                return true;
            }
            return false;
        }

        public void transferir(ContaBancaria destino, double valor) {
            if (destino != null && sacar(valor)) {
                destino.depositar(valor);
            }
        }
    }

    static int buscarPorConta(ContaBancaria[] contas, int numero) {
        for (int i = 0; i < contas.length; i++) {
            if (contas[i].getConta() == numero) {
                return i;
            }
        }
        return -1;
    }

    static void transferirPorNumero(ContaBancaria[] contas, int origem, int destino, double valor) {
        int posOrigem = buscarPorConta(contas, origem);
        int posDestino = buscarPorConta(contas, destino);

        if (posOrigem == -1 || posDestino == -1) {
            System.out.println("Conta não encontrada.");
            return;
        }

        contas[posOrigem].transferir(contas[posDestino], valor);
    }

    public static void main(String[] args) {
        ContaBancaria[] contas = {
            new ContaBancaria("José Almeida", 101, 10011, 500.0),
            new ContaBancaria("Francisca Lima", 201, 10022, 1200.0),
            new ContaBancaria("Raimundo Costa", 102, 20011, 300.0)
        };

        transferirPorNumero(contas, 10022, 20011, 200.0);
        transferirPorNumero(contas, 99999, 10011, 50.0);

        for (ContaBancaria conta : contas) {
            System.out.println(conta.getConta() + " | " + conta.getTitular() + " | " + conta.getSaldo());
        }
    }
}