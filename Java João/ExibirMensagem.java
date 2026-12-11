import java.util.Scanner;

public class ExibirMensagem {
    public static void main(String[] args) {
        Scanner monitor = new Scanner(System.in);
        String nome = monitor.nextLine();

        exibirMensagem();
        exibirMensagem(nome);

        monitor.close();
    }
    //SEM PARAMETROS
    static void exibirMensagem(){
        System.out.println("Bem-vindo(a) ao sistema!");
    }
    //COM PARAMETROS
    static void exibirMensagem(String nome){
        System.out.println("Bem-vindo(a) ao sistema, "+nome);

    }
}
