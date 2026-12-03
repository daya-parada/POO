package Ex02;

import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {

        Edificio WorldTradeCenter = new Edificio("World Trade Center", "Rua dos estados unidos", "Nova York",  "Cinza", 0, true);

        //imprime com encapsulamento .get
        System.out.println(WorldTradeCenter.getNome());
        System.out.println(WorldTradeCenter.getRua());
        System.out.println(WorldTradeCenter.getCidade());
        System.out.println(WorldTradeCenter.getCorDaFachada());
        System.out.println(WorldTradeCenter.getNumeroDeAndares());
        System.out.println(WorldTradeCenter.getGaragem());

        //modifica a cor com .set
        WorldTradeCenter.setCorDaFachada("Preta");

        //imprime com .get
        System.out.print(WorldTradeCenter.getNome() + "tem a cor da fachada: ");
        System.out.println(WorldTradeCenter.getCorDaFachada());

        //
    }

}


