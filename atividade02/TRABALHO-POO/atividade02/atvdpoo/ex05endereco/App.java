public class App {
    public static void main(String[] args) throws Exception {
        Pessoa p1 = new Pessoa("Moises", 19, new Endereço("Rua 7", 982));
        p1.Mostrardados();
        Pessoa p2 = new Pessoa("Elane", 30, new Endereço("Rua 6", 489));
        p2.Mostrardados();
    }
}
