public class Gerente extends Funcionarios {

    public Gerente(String nome, double matricula, double salarioBase) {
        super(nome, matricula, salarioBase);
    }
    @Override
    void calcularSalario(){
        double bonus = salarioBase * 0.25;
        double salarioFinal = salarioBase + bonus;

        System.out.println("Salario final R$ "+salarioFinal);
    }
}
