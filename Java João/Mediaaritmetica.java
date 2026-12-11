import java.util.Scanner;

public class Mediaaritmetica {
    public static void main(String[] args) {
        double num1;
        double num2;
        double num3;
        double num4;

        Scanner monitor = new Scanner(System.in);

        System.out.println("Informe uma nota:");
        num1 = monitor.nextDouble();
        monitor.nextLine();

        System.out.println("Informe a segunda nota:");
        num2 = monitor.nextDouble();
        monitor.nextLine();

        System.out.println("Informe a terceira nota:");
        num3 = monitor.nextDouble();
        monitor.nextLine();

        System.out.println("Informe a quarta nota:");
        num4 = monitor.nextDouble();

        double soma = num1+num2+num3+num4;
        double media = soma/4;
        System.out.println("A média das notas é:" + media);

        monitor.close();
    
    }
}
