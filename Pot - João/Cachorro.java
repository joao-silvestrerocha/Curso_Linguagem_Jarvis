public class Cachorro extends Animal {
    String raca;

    public Cachorro(String nome, int idade, double peso, String raca){
        //Super: inicializa os atributos da classe-pai
        super(nome, idade, peso);
        this.raca = raca;
    }

    /*Anotação: O metodo e o mesmo, mas faz coisas diferentes
    Os comandos desse metodo serão especificos dessa classe
    */
    @Override
    void emitirSom(){
        System.out.println(this.nome + " Au au!");
    }
    void abanarRabo(){

    }
}


