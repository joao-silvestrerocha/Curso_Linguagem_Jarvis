public class Clt extends Funcionarios {

    public Clt(String nome, double matricula, double salarioBase) {
        super(nome, matricula, salarioBase);
    }
    @Override
    void calcularSalario(){
        double bonus = salarioBase * 0.10;
        double salarioFinal = salarioBase + bonus;
     
        System.out.println("Salario final R$ "+salarioFinal);
         
    }

}
