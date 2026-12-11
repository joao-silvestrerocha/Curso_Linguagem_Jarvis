import java.util.Scanner;

public class Calculadoras {
    public static void main(String[] args) {
        Scanner monitor = new Scanner(System.in);
        double valor = monitor.nextInt();
        double desconto = calcularDesconto(valor);

        double valorFinal = valor - desconto;
        exibir(desconto, valorFinal);

        monitor.close();
    }
    static double calcularDesconto(double valor){
        double desconto;
        if(valor >=200){
             desconto = valor*0.15;
             return desconto;
            }

        return 0;
    }
    static void exibir(double desconto, double valorFinal){
        System.out.println("Valor do desconto: "+ desconto);
        System.out.println("Total da compra: "+valorFinal);
    }
}
