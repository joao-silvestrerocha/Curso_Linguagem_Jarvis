import java.util.Scanner;

public class Dobro {
    public static void main(String[] args) {
       Scanner monitor = new Scanner(System.in);
        int calcular = monitor.nextInt();
        int dobro = calcularDobro(calcular);

        exibirDobro(dobro);

        monitor.close();
    }
    static int calcularDobro(int calcular){
        int dobro = calcular*2;
        return dobro;
    }
    static void exibirDobro(int dobro){
        System.out.println(dobro);
    }
}
