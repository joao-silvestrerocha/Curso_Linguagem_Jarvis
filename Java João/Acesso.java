import java.util.Scanner;

public class Acesso {
    public static void main(String[] args) {
        String senhaCadastrada = "java123";

        Scanner monitor = new Scanner(System.in);
        String senhaDigitada = monitor.nextLine();

        if(senhaCadastrada.equals(senhaDigitada)){
            System.out.println("Acesso Permitido!");
        } else {
            System.out.println("Senha incorreta!");
        }
        monitor.close();
    }
}
