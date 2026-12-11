import java.util.Scanner;

public class LojaVirtual {
    public static void main(String[] args) {
        Scanner monitor = new Scanner(System.in);
        
        String regiao;
        double valorCompra;
        double frete;
        double total;
        
        System.out.println("Qual é o valor da compra?");
        valorCompra = monitor.nextDouble();
        monitor.nextLine();

        System.out.println("Informe a sua região:");
        regiao = monitor.nextLine();

        if(valorCompra >=200){
            frete =0;
        }else if(regiao.equals("Sudeste")){
            frete =10;
        }else{
            frete =20;
        }

        total = valorCompra + frete;

        System.out.println("Valor da compra: R$" +  valorCompra);
        System.out.println("Valor do frete: R$" + frete);
        System.out.println("Total da compra: R$" + total);

        monitor.close();
    }
}
