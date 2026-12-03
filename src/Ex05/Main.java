package Ex05;

public class Main {
    public static void main(String[] args) {

        Carro meuCarro = new Carro("Fiat", "Uno","verde vomito", 1991 );
        Carro meuOutroCarro = new Carro("Fiat", "Uno","verde vomito", 1991 );

        System.out.println(meuCarro.ligar());
        System.out.println(meuOutroCarro.ligar());

    }
}
