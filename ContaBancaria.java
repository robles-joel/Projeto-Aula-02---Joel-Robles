public class ContaBancaria {
    // Atributos privados
    private String numeroConta;
    private double saldo;
    private Cliente titular; // Associação entre classes (Conta tem um Cliente)

    // Método Construtor
    public ContaBancaria(String numeroConta, double saldo, Cliente titular) {
        this.numeroConta = numeroConta;
        this.saldo = saldo;
        this.titular = titular;
    }

    // Getters e Setters
    public String getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Cliente getTitular() {
        return titular;
    }

    public void setTitular(Cliente titular) {
        this.titular = titular;
    }

    // Método para realizar depósitos
    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado na conta " + this.numeroConta);
        } else {
            System.out.println("Valor de depósito inválido!");
        }
    }

    // Método para realizar saques com validação de saldo
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido!");
        } else if (valor <= this.saldo) {
            this.saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado na conta " + this.numeroConta);
        } else {
            System.out.println("Saldo insuficiente para o saque de R$ " + valor + " na conta " + this.numeroConta);
        }
    }

    // Método para exibir dados da conta e do titular associado
    public void exibirDados() {
        System.out.println("===============================");
        System.out.println("Número da Conta: " + this.numeroConta);
        System.out.println("Titular: " + this.titular.getNome()); // Acesso ao atributo da classe associada
        System.out.println("Saldo Atual: R$ " + this.saldo);
        System.out.println("===============================");
    }
}