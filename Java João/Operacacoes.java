import java.util.Scanner;

public class Operacacoes {
    public static void main(String[] args) {
        String nome;
        int idade;
        String cidade;

        //Entrada de Dados no Java
        Scanner Teclado = new Scanner(System.in);

        //Recebendo informações do usuário
        System.out.println("Informe o seu nome:");
        nome = Teclado.nextLine();

        System.out.println("Informe a sua idade:");
        idade = Teclado.nextInt();
        Teclado.nextLine();

        System.out.println("Informe a sua cidade natal:");
        cidade = Teclado.nextLine();

        //Saida de Dados

        System.out.println("Seja Bem vindo(a), " + nome);
        System.out.println("Você tem " + idade + "anos");
        System.out.println("Você mora em " + cidade);

        Teclado.close();
    }
}

        