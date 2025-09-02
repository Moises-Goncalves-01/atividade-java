package atividade02.atvdpoo.ex04produtos;


public class Produto {
    private final String Nome;
    private double Preço;

    public Produto(String nome, double preço) {
        Nome = nome;
        Preço = preço;
    }

    public String getNome() {
        return Nome;
    }

    public double getPreço() {
        return Preço;
    }

    public void setPreço(double preço) {
        if (preço < 0) {
            System.out.println("Preço invalido");
            return;
        }
        Preço = preço;

    }

}