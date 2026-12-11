import java.util.Scanner;

public class parImpar {
    public static void main(String[] args) {
        Scanner monitor = new Scanner(System.in);
        
        int numero = monitor.nextInt();

        if(numero %2 == 0){
            System.out.println("Par");
        } else{
            System.out.println("O número e Impar!");
        }
        monitor.close();
    }
}
