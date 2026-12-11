import java.util.Scanner;

public class Diferença {
    public static void main(String[] args) {
        int numero1;
        int numero2;

        Scanner monitor = new Scanner(System.in);

        System.out.println("Informe um número:");
        numero1 = monitor.nextInt();
        monitor.nextLine();

        System.out.println("Informne outro número:");
        numero2 = monitor.nextInt();

        int diferenca = numero1 - numero2;
        System.out.println("A diferença é:" + diferenca);

        monitor.close();
    }
}
