import java.util.ArrayList;

public class Aluno {
    private String nome;
    private double nota1;
    private double nota2;
    private double nota3;


    ArrayList<Aluno> alunos ;

    public Aluno(){

    }


    public Aluno(String nome, double nota1, double nota2, double nota3) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }


    public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public double getNota1() {
        return nota1;
    }


    public void setNota1(double nota1) {
        this.nota1 = nota1;
        if(nota1 >= 0 && nota2 <= 10){
            this.nota1 = nota1;
        }
    
    }


    public double getNota2() {
        return nota2;
    }


    public void setNota2(double nota2) {
        this.nota2 = nota2;
        if(nota1 >= 0 && nota2 <= 10){
            this.nota2 = nota2;

        }
    }

    public double getNota3() {
        return nota3;
    }


    public void setNota3(double nota3) {
        this.nota3 = nota3;
         if(nota1 >= 0 && nota2 <= 10){
            this.nota3 = nota3;
         } else {
            System.out.println("A nota é inválida!");
         }
    }

    double calcularMedia(double notas1, double notas2, double notas3){
        double media = (nota1 + nota2 + nota3)/3;
        return media;
    }
    void exibirAvaliacao(double media){
        if ( media >= 7){
            System.out.println("Aprovado!");
        } else if (media >= 5){
            System.out.println("Recuperação.");
        } else {
            System.out.println("Reprovado!");
        }
    }

}
