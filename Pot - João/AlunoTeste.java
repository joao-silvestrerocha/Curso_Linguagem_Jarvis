public class AlunoTeste {
    public static void main(String[] args) {
    Aluno aluno1 = new Aluno("Joao", 8, 9, 10);

    double mediaAluno1 = aluno1.calcularMedia(8, 9, 10);

    System.out.println("Nome:" + aluno1.getNome());
    System.out.println(mediaAluno1);
    aluno1.exibirAvaliacao(mediaAluno1);

    Aluno aluno2 = new Aluno("David", 7, 7, 7);
    
    double mediaAluno2 = aluno2.calcularMedia(0, 0, 0);

    System.out.println("Nome:" + aluno2.getNome());
    System.out.println(mediaAluno2);
    aluno1.exibirAvaliacao(mediaAluno2);



    Aluno aluno3 = new Aluno("Joelma", 8, 7, 9);
    double mediaAluno3 = aluno3.calcularMedia(0, 0, 0);

    System.out.println("Nome:" + aluno3.getNome());
    System.out.println(mediaAluno3);
    aluno1.exibirAvaliacao(mediaAluno3);

    }
}
