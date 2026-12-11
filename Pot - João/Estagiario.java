public class Estagiario extends Funcionarios{

    public Estagiario(String nome, double matricula, double salarioBase) {
        super(nome, matricula, salarioBase);
    }
    @Override
    void calcularSalario(){
        double salarioFinal = salarioBase + 200;

        System.out.println("Salario final R$ "+salarioFinal);
    }
    
}
