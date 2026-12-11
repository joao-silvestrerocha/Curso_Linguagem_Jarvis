import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner monitor = new Scanner(System.in);
        
        int tabuada;

        System.out.println("Informe um número inteiro:");
        tabuada = monitor.nextInt();

        int contador =0;
        while(contador < 10){
            System.out.print(tabuada + "X" + contador + "=" + tabuada * contador);
            monitor.nextLine();
            contador++;
        }
        
        monitor.close();
    }
}
