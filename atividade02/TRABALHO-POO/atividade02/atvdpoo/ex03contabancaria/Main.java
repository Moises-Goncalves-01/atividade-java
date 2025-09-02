package atividade02.atvdpoo.ex03contabancaria;

public class Main {
    public static void main(String[] args) throws Exception {
        ContaBancaria conta = new ContaBancaria(29, 4000);
        System.out.println("Numero da conta: "+conta.getNumerodaconta()+" Saldo: "+" "+ conta.getSaldo());
        conta.Depositar(1000);
        System.out.println("Numero da conta: "+conta.getNumerodaconta()+" Depositar:500 "+" Saldo: "+" "+ conta.getSaldo());
        conta.Sacar(600);
        System.out.println("Numero da conta: "+conta.getNumerodaconta()+" Sacar:200 "+""+" Saldo: "+" "+ conta.getSaldo());

    }
}