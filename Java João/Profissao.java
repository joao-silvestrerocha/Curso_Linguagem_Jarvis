import java.util.Scanner;

public class Profissao {
    public static void main(String[] args) {
        String nome;
        String profissao;
        int anos;
        double salario;

        Scanner monitor = new Scanner(System.in);

        System.out.println("Qual é o seu nome?");
        nome = monitor.nextLine();

        System.out.println("Qual é a sua profissão?");
        profissao = monitor.nextLine();

        System.out.println("Quntos anos de experiencia?");
        anos = monitor.nextInt();

        System.out.println("Qual é a sua pretensão salarial?");
        salario = monitor.nextDouble();

        System.out.println("Olá:" + nome);
        System.out.println("A sua profissão é:" + profissao);
        System.out.println("Tempo de experiencia:" + anos);
        System.out.println("Pretensão salarial:" + salario);

        monitor.close();

    }
}
