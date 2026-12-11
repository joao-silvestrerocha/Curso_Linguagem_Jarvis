public class Gato extends Animal{
    String corPelo;

     public Gato(String nome, int idade, double peso, String corPelo){
        //Super: inicializa os atributos da classe-pai
        super(nome, idade, peso);
        this.corPelo = corPelo;
    }

    @Override
    void emitirSom(){
        System.out.println("Miaw!");

    }
}
