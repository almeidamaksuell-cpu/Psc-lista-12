public class ContaBancaria {
    
    private String numeroConta;
    private String titular;
    private double saldo;
    
    public ContaBancaria(String numeroConta, String titular) {
        this.setNumeroConta(numeroConta);
        this.setTitular(titular);
        this.saldo = 0.0;
    }
    
    public String getNumeroConta() {
        return this.numeroConta;
    }
    
    public String getTitular() {
        return this.titular;
    }
    
    public double getSaldo() {
        return this.saldo;
    }
    
    public void setNumeroConta(String numeroConta) {
        if (numeroConta != null && !numeroConta.trim().isEmpty()){
            this.numeroConta = numeroConta;
        } else {
            System.err.println("ERRO: Número da conta não pode ser nulo ou vazio.");
        }
    }
        
    public void setTitular(String titular) {
        if (titular != null && !titular.trim().isEmpty()){
            this.titular = titular;
        } else {
            System.err.println("ERRO: O titular da conta não pode ser nulo ou vazio.");
        }
    }
    
    public void depositar(double valor){
        if (valor > 0){
            this.saldo += valor;
            System.out.printf("SUCESSO! Depósito de R$%.2f realizado. Saldo atual: R$%.2f%n", valor, this.saldo);
        } else {
            System.err.println("ERRO: O valor do depósito precisa ser positivo.");
        }
    }
    
    public void sacar(double valor){
        if (valor <= 0){
            System.err.println("ERRO: O valor precisa ser positivo para realizar o saque.");
            return;
        }

        if (valor <= this.saldo) {
            this.saldo -= valor;
            System.out.printf("SUCESSO! Saque de R$%.2f realizado. Saldo atual: R$%.2f%n", valor, this.saldo);
        } else {
            System.err.printf("ERRO! Saldo Insuficiente! Tentativa de saque R$%.2f. Saldo disponível: R$%.2f.%n", valor, this.saldo);
        }
    }
}