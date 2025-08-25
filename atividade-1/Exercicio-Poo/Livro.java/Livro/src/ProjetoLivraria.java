public class ProjetoLivraria {
    public static void main(String[] args) {
        
        Livro obj1 = new Livro();
        Livro obj2 = new Livro();

      
        obj1.titulo = "Quem pensa enriquece!";
        obj1.numeroPaginas = 232;
        obj1.anoPublicacao = 1937;
        obj1.preco = 29.99;

        obj2.titulo = "A cabana";
        obj2.numeroPaginas = 192;
        obj2.anoPublicacao = 2000;
        obj2.preco = 56.90;

        
        System.out.println("Livro 1: " + obj1.titulo + " - R$ " + obj1.preco);
        System.out.println("Livro 2: " + obj2.titulo + " - R$ " + obj2.preco);

        
        obj1.cadastrar();
        obj1.vender();
    }
}