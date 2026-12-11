public class ContaCorrente2 extends ContaBancaria{

    public ContaCorrente2(int numeroDaConta, String nomeDoTitular, double saldo) {
        super(numeroDaConta, nomeDoTitular, saldo);
    }
    @Override
    void sacar(double valorSaque){
       this.setSaldo(getSaldo() - valorSaque);

        //Taxa de R$5
        this.setSaldo(getSaldo() - 5);
    }


}
