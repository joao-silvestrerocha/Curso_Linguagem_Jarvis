import java.util.Scanner;

public class Produto {
    public static void main(String[] args) {
        
        String nomeDoProduto;
        int codigo;
        String categoria;
        double preco;

        Scanner monitor = new Scanner(System.in);

        System.out.println("Informe o nome do produto:");
        nomeDoProduto = monitor.nextLine();

        System.out.println("Informe o Codigo de indetificação do produto:");
        codigo = monitor.nextInt();
        monitor.nextLine();
        
        System.out.println("Informe a categoria do produto:");
        categoria = monitor.nextLine();
        
        System.out.println("Informe o preço do produto:");
        preco = monitor.nextDouble();

        System.out.println("O Produto é:" + nomeDoProduto);
        System.out.println("O Codigo do produto é:" + codigo);
        System.out.println("A Categoria do produto é:" + categoria);
        System.out.println("Valor do produto é:" + preco);


        monitor.close();







    }
}
