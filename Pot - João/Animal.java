public class Animal {
    String nome;
    int idade; 
    double peso;

    public Animal (String nome, int idade, double peso){
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
    }

    void emitirSom(){
        System.out.println("O animal está emitindo som.");
    }
    void mostrarAnimal(){
    }
}
