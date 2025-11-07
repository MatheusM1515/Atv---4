public class ContaBancaria {
    public String titular;
    private int numeroConta;
    private double saldo;

    public ContaBancaria (String titular, int numeroConta) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = 0;
    }

    public String getTitular() {
        return this.titular;
    }
    public void setTitular(String titular) {
        this.titular = titular;
    }

    public int getNumeroConta() {
        return this.numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void depositar(double valor) {
        this.saldo += valor;
    }

    public void sacar(double valor) {
        if (this.saldo - valor < 0) {
            System.out.println("Saldo insuficiente!");
        } else {
            this.saldo -= valor;
        }
    }

    public void exibirInformacoes() {
        System.out.println("=============== Informações da Conta Bancária ===============");
        System.out.println("O nome do titular é " + this.titular);
        System.out.println("O número da conta é  " + this.numeroConta);
        System.out.println("O saldo é " + this.saldo);

        }
    }

