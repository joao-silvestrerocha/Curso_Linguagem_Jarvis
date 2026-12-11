public class ContaBancaria {
    private int numeroDaConta;
    private String nomeDoTitular;
    private double saldo;

    public ContaBancaria(int numeroDaConta, String nomeDoTitular, double saldo) {
        this.numeroDaConta = numeroDaConta;
        this.nomeDoTitular = nomeDoTitular;
        this.saldo = saldo;
    }
    
    public int getNumeroDaConta() {
        return numeroDaConta;
    }
    public void setNumeroDaConta(int numeroDaConta) {
        this.numeroDaConta = numeroDaConta;
    }
    public String getNomeDoTitular() {
        return nomeDoTitular;
    }
    public void setNomeDoTitular(String nomeDoTitular) {
        this.nomeDoTitular = nomeDoTitular;
    }
    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    void sacar(double valorSaque){
        setSaldo(getSaldo() - valorSaque);
    }
    void depositar(double valorDeposito){
        setSaldo(getSaldo() + valorDeposito);
    }
    void consultarSaldo(){
        System.out.println("Saldo R$" + getSaldo());
    }
}
