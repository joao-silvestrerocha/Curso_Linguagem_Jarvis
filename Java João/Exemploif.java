import java.util.Scanner;

public class Exemploif {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int numeroInteiro = teclado.nextInt();

        if (numeroInteiro >= 0){
            System.out.println("Número Positivo!");
        } else{
             System.out.println("Número negativo!");
        }
        teclado.close();
    }
}
