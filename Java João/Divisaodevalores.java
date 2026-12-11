import java.util.Scanner;

public class Divisaodevalores {
    public static void main(String[] args) {
        int numero1;
        int numero2;

        Scanner monitor = new Scanner(System.in);

        System.out.println("Informe um número:");
        numero1 = monitor.nextInt();
        monitor.nextLine();

        System.out.println("Informe outro número:");
        numero2 = monitor.nextInt();

        int divisao = numero1/numero2;

        System.out.println("O resultado é:" + divisao);

        monitor.close();
    }
}
