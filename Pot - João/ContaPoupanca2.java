public class ContaPoupanca2 extends ContaBancaria {

    public ContaPoupanca2(int numeroDaConta, String nomeDoTitular, double saldo) {
        super(numeroDaConta, nomeDoTitular, saldo);
    }
    @Override
     void aplicarRendimento(){
        double rendimento = this.getSaldo() * 00.5;
        this.setSaldo(this.getSaldo() + rendimento);

     }
}
