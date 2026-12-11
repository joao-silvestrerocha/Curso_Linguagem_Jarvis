import java.util.Scanner;

public class ExercicioWhile {
    public static void main(String[] args) {
        Scanner monitor = new Scanner(System.in);

        String palavra = monitor.nextLine();

        int repeticoes = monitor.nextInt();
        monitor.nextLine();

        int contador = 0;
        while (contador < repeticoes){
            System.out.println(palavra);
            contador++;
        }
        monitor.close();
    }
}
