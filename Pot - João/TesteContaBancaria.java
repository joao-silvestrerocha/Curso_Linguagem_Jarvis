public class TesteContaBancaria {
    public static void main(String[] args) {
        ContaCorrente2 cc = new ContaCorrente2(12345, "Joao", 5000);

        System.out.println("------------Conta Corrente");
        cc.depositar(0);
        cc.consultarSaldo();

        cc.consultarSaldo();
        

    }
}
