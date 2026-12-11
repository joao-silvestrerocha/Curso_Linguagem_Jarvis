import java.util.Scanner;

public class Compras {
    public static void main(String[] args) {
        
        double preco1;
        double preco2;
        double preco3;

        Scanner monitor = new Scanner(System.in);

        System.out.println("Infome o valor do primeiro produto:");
        preco1 = monitor.nextDouble();
        monitor.nextLine();

        System.out.println("Informe o valor do segundo produto:");
        preco2 = monitor.nextDouble();
        monitor.nextLine();

        System.out.println("Informe o valor do terceiro produto:");
        preco3 = monitor.nextDouble();

        double soma = preco1+preco2+preco3;
        System.out.println("O valor total da compra é de:" + soma);

        monitor.close();

    }
}
