public class SistemaBanco {
    public static void main(String[] args) {
        // 1. Instanciando 2 objetos da classe Cliente
        Cliente cliente1 = new Cliente("Ana Silva", "123.456.789-00");
        Cliente cliente2 = new Cliente("Carlos Souza", "987.654.321-11");

        // 2. Instanciando 2 objetos da classe ContaBancaria e associando aos clientes
        ContaBancaria conta1 = new ContaBancaria("1001-X", 500.00, cliente1);
        ContaBancaria conta2 = new ContaBancaria("2002-Y", 1200.00, cliente2);

        // 3. Exibindo estado inicial das contas
        System.out.println("--- ESTADO INICIAL ---");
        conta1.exibirDados();
        conta2.exibirDados();

        // 4. Executando operações financeiras
        System.out.println("\n--- REALIZANDO OPERAÇÕES ---");
        
        // Operações na conta 1
        conta1.depositar(250.00);
        conta1.sacar(100.00);

        // Operações na conta 2 (incluindo teste de tentativa de saque sem saldo suficiente)
        conta2.sacar(1500.00); // Deve recusar por saldo insuficiente
        conta2.sacar(300.00);  // Deve permitir

        // 5. Exibindo dados atualizados após as operações
        System.out.println("\n--- ESTADO FINAL DAS CONTAS ---");
        conta1.exibirDados();
        conta2.exibirDados();
    }
}