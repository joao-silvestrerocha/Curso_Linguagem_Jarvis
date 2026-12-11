import java.util.Scanner;

public class Cinema {
    public static void main(String[] args) {
        Scanner monitor = new Scanner(System.in);

        int idade;
        boolean estudante;
        double valor;
        double valorFinal;
        double desconto;

        System.out.println("Informe a sua idade:");
        idade = monitor.nextInt();
        monitor.nextLine();

        System.out.println();
        estudante = monitor.nextBoolean();

        if(idade >=60){
            desconto = valor* 0.5;
        }else if(estudante == s || idade <60){
            desconto = valor* 0.3;
        }else{
            System.out.println("Valor integral!");
        }

        
    }
}

