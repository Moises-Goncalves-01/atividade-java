public class ProjetoCliente {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente();
        cliente1.nome = "Moises Gonçalves";
        cliente1.email = "moises@email.com";
        cliente1.telefone = "1212-1212";

        cliente1.cadastrar();
        cliente1.comprar();
        cliente1.email();
        cliente1.telefone();
    }
}