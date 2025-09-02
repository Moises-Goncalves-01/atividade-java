package atividade02.atvdpoo.ex02carro;

public class Main {
    public static void main(String[] args) throws Exception {
        Carro civic = new Carro ("civic", 2010);
        System.out.println("modelo: "+civic.getMarca()+" Ano: "+civic.getAno());
    }
}