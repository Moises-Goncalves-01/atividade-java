public class IdadesMaior18 {
    public static void main(String[] args) {
        int idades[] = {17, 12, 18, 30, 14, 45, 19, 16, 25, 20};

        System.out.println("Idades que sao maiores que 18 Anos:");

        for (int i = 0; i < idades.length; i++) {
            if (idades[i] > 18) {
                System.out.println(idades[i]);
            }
        }
    }
}