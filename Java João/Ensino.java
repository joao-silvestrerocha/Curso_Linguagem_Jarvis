import java.util.Scanner;

public class Ensino {
    public static void main(String[] args) {
        String nome;
        String curso;
        String instituicao;
        int semestre;

        Scanner monitor = new Scanner(System.in);

        System.out.println("Informe o seu nome:");
        nome = monitor.nextLine();

        System.out.println("Informe o seu curso:");
        curso = monitor.nextLine();

        System.out.println("Informe a instituição de ensino:");
        instituicao = monitor.nextLine();

        System.out.println("Qual é o semestre que você está?");
        semestre = monitor.nextInt();
         monitor.nextLine();

        System.out.println("Olá" + nome);
        System.out.println("O curso é:" + curso);
        System.out.println("A instituição de ensino é:" + instituicao);
        System.out.println("O semestre que você está:" + semestre);


        monitor.close();

    }
}
