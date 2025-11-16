public class TesteEncapsulamento {

    public static void main (String[] args) {
        System.out.println("--- Início do Teste de Encapsulamento ---");

        ContaBancaria minhaConta = new ContaBancaria("07423-2", "Maksuel Almeida");
        System.out.println("\n1. Conta criada: " + minhaConta);
        System.out.println("----------------------------------------");


        System.out.println("2. Tentativa de acesso direto aos atributos (e.g., conta.saldo = 500.0;) resulta em erro de compilação, PROVANDO O ENCAPSULAMENTO.");
        System.out.println("----------------------------------------");


        System.out.println("3. Testando Setters e Getters:");
        
        minhaConta.setTitular("Maksuel Almeida");
        System.out.println("Titular atualizado: " + minhaConta.getTitular());

        minhaConta.setNumeroConta(null); 

        System.out.println("Número da Conta: " + minhaConta.getNumeroConta());
        System.out.println("----------------------------------------");

        System.out.println("4. Testando Métodos de Transação (Lógica de Negócio):");

        minhaConta.depositar(1000.00); 

        minhaConta.depositar(-50.00);

        minhaConta.sacar(250.50); 

        minhaConta.sacar(800.00);
        minhaConta.sacar(-10.00); 
        System.out.println("----------------------------------------");


        double saldoFinal = minhaConta.getSaldo();
        System.out.printf("5. Saldo final da conta (via getSaldo()): R$ %.2f%n", saldoFinal);
        System.out.println("Conta final: " + minhaConta);

        System.out.println("--- Fim do Teste de Encapsulamento ---");
    }
}