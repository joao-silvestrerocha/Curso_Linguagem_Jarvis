import java.util.ArrayList;

public class Cliente {
    private String nome;
    private int cpf;
    private String email;

    
    ArrayList<Conta> contas;

    public Cliente(){
        
    }

    public Cliente(String nome, int cpf, String email){
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
    }


    public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public int getCpf() {
        return cpf;
    }


    public void setCpf(int cpf) {
        if (cpf >0){
        this.cpf = cpf;
        }
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }

}