package atividade02.atvdpoo.ex01pessoa;

public class Main {
    public static void main(String[] args) throws Exception {
        Pessoa Elane = new Pessoa( "Elane", 30);
        Pessoa Moises = new Pessoa("Moises", 19);
        System.out.println("Nome: "+Elane.nome+" Idade: "+" "+Elane.idade);
        System.out.println("Nome: "+Moises.nome+" Idade: "+" "+Moises.idade);
    }
}