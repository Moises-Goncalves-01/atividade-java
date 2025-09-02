package atividade02.atvdpoo.ex06biblioteca;

public class App {
    public static void main(String[] args) throws Exception {
    Biblioteca biblioteca = new Biblioteca(6);

    Livro livro1 = new Livro("Quem pensa enriquecer", "Primo rico");
    Livro livro2 = new Livro("acabana", "funalo");
    Livro livro3 = new Livro("harry potter e a pedra filosofal", "J.K. Rowling");

    biblioteca.adicionarLivro(livro1);
    biblioteca.adicionarLivro(livro2);
    biblioteca.adicionarLivro(livro3);

    biblioteca.mostrarlivros();

    biblioteca.emprestarlivro("Quem pensa enriquecer");
    biblioteca.devolverlivro("Quem pensa enriquecer");

    biblioteca.mostrarlivros();
    }
}