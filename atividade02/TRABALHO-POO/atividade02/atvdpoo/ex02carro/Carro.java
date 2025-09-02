package atividade02.atvdpoo.ex02carro;

public class Carro {
    private final String Marca;
    private final int Ano;

    public String getMarca() {
        return this.Marca;
    }

    public int getAno() {
        return this.Ano;
    }

    public Carro(String Marca, int Ano) {
        this.Marca = Marca;
        this.Ano = Ano;
    }
}