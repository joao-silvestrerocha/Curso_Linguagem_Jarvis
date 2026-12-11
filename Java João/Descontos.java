import java.util.Scanner;

public class Descontos {
    public static void main(String[] args) {
        Scanner monitor = new Scanner(System.in);
        
        double valor;
        double desconto;
        double valorFinal;

        System.out.println("Valor da compra!");
        valor = monitor.nextDouble();

        if(valor >= 200){
            desconto = valor *10/100;
            valorFinal = valor - desconto;
        }else {
            valorFinal = valor;
        }
        System.out.println("Valor total:" + valorFinal);

        monitor.close();
    }
}
