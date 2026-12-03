package Ex06;

public class Main {
    public static void main(String[] args) {
        Livro theAbyss = new Livro("O Abismo", "Margaret Yourcernar", "Romance Histórico", 1000, "0-306-40615-2");
        Livro mistsOfAvalon = new Livro ("As Brumas de Avalon","MZB", "Romance Histórico", 400, "0-306-40615-3");

        theAbyss.exibirDetalhes();
        mistsOfAvalon.exibirDetalhes();
    }
}
