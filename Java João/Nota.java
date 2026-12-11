import java.util.Scanner;

public class Nota {
    public static void main(String[] args) {
        Scanner monitor = new Scanner(System.in);
        
        int nota;

        System.out.println("Informe uma nota de 0 a 10:");
        nota = monitor.nextInt();

        if(nota <0 || nota >10){
             System.out.println("Nota inválida!");
        }else if(nota >=7){
            System.out.println("Aprovado!");
        }else if(nota >=5){
            System.out.println("Recuperação!");
        }else{
            System.out.println("Reprovado!");
        }
        monitor.close();
    }
}
