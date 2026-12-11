public class Banco {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Joao", 2, "joao@gmail.com");
        Cliente cliente2 = new Cliente("David", 1, "dvd@gmail.com");
        cliente1.setNome("Joao");
        cliente1.setCpf(2); 
        cliente1.setEmail("joao@gmail.com");

        System.out.println(cliente1.getNome());
        System.out.println(cliente1.getCpf());
        System.out.println(cliente1.getEmail());

        cliente2.setNome("David");
        cliente2.setCpf(1);
        cliente2.setEmail("dvd@gmail.com");

        System.out.println(cliente2.getNome());
        System.out.println(cliente2.getCpf());
        System.out.println(cliente2.getEmail());

    }
}