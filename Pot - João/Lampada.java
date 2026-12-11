public class Lampada {
    boolean ligada = false;

    void ligarLampada(){
        if (this.ligada == true){
            System.out.println("A lampada já está ligada!");
        } else {
            this.ligada = true;
        }
    }
    void desligarLampada(){
        if (this.ligada == false){
            System.out.println("A lampada já está desligada.");
        } else {
            this.ligada = false;
        }
    }
    void alternarLampada(){
        this.ligada = !this.ligada;
    }
    void estaLigada(){
        if (this.ligada == true){
            System.out.println("Está ligada!");
        } else {
            System.out.println("Está desligada.");
        }
    }
}

