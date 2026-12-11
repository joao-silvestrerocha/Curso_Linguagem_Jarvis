import java.util.Scanner;

public class Notaaluno {
    public static void main(String[] args) {
        Scanner monitor = new Scanner(System.in);

        double notaAluno;

        System.out.println("Informe a sua nota:");
        notaAluno = monitor.nextDouble();

        if (notaAluno>= 6) {
            System.out.println("Aprovado!");
        } else if (notaAluno >= 4){
            System.out.println("Recuperação!");
        } else {
            System.out.println("Reprovado!");
        }
        monitor.close();
    }
}
