import java.util.Scanner;

public class MediaNota {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);

        double notas[] = new double[4];
        double soma = 0;
        
        for (int i = 0; i < 4; i++) {
            System.out.print("Informe a nota " + (i + 1) + ": ");
            notas[i] = Scanner.nextDouble();
            soma = soma + notas[i];
        }

        double media = soma / 4;
        System.out.print("Média: " + media);
    }
}