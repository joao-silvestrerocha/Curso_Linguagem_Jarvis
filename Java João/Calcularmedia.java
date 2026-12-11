public class Calcularmedia {
    public static void main(String[] args) {
        int nota1 = 9;
        int nota2 = 7;

        double media = calcularMedia(nota1, nota2);
        exibirMedia(media);
    }

    public static double calcularMedia(int nota1, int nota2){
        double media = (nota1 + nota2)/2;
        return media;
        
    }

    public static void exibirMedia(double media){
        System.out.println(media);
    }

}
