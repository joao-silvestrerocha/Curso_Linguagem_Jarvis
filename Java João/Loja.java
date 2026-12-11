import java.util.Scanner;

public class Loja {
    public static void main(String[] args) {
        Scanner monitor = new Scanner(System.in);
        
        double freteGratis;

        System.out.println("Informe o valor da compra!");
        freteGratis = monitor.nextDouble();

        if(freteGratis >= 100){
            System.out.println("Você ganhou frete grátis!");
        }else{
            System.out.println("Voê não ganhou frete grátis!");
        }
        monitor.close();
    }
}
