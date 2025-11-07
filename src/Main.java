public class Main {
    public static void main(String[] args) {

        ContaBancaria conta1 = new ContaBancaria("Marcel", 235545);
        conta1.setNumeroConta(65445664);
        conta1.setTitular("Marcel Philippe");
        conta1.depositar(500);
        conta1.sacar(300);
        conta1.exibirInformacoes();


        ContaBancaria conta2 = new ContaBancaria("Hudson", 234544);
        conta2.depositar(200);
        conta2.sacar(50);
        conta2.exibirInformacoes();
    }
}