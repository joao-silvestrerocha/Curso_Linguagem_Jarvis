public class TesteFuncionarios {
    public static void main(String[] args) {
    Clt fun1 = new Clt("João", 26082003, 3000);
    fun1.calcularSalario();

    Estagiario esta = new Estagiario("Valeria", 32483944, 2500);
    esta.calcularSalario();

    Gerente ger = new Gerente("DvD", 23553456, 4000);
    ger.calcularSalario();
    }
}
