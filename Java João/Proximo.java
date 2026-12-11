import java.util.Scanner;

public class Proximo {
    public static void main(String[] args) {
        Scanner monitor = new Scanner(System.in);

        float mediaTurma =0;
        float notas;

        for(float i = 0; i <5; i++){
            System.out.println("Informe a nota"+ 1);
            notas = monitor.nextFloat();
            mediaTurma += notas;
        }

        System.out.println(mediaTurma /= 5);

        monitor.close();
    }
}
