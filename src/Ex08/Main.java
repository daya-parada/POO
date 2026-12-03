package Ex08;

public class Main {
    public static void main(String[] args) {

        Produto tecladoLenovo = new Produto("Teclado Lenovo", 30);
        Produto tecladoApple = new Produto("Teclado Apple", 130);
        Produto tecladoHP = new Produto("Teclado HP", 25);

        // adquire stock
        tecladoLenovo.adquireStock(50);
        tecladoApple.adquireStock(50);
        tecladoHP.adquireStock(50);

        //tenta realizar uma compra valida
        tecladoLenovo.venderProduto(2); //stock=48

        //tenta realizar uma compra invalida
        tecladoLenovo.venderProduto(100);

        //altera o preço de um produto
        tecladoLenovo.setPreco(45);
        System.out.println("Preço :" + tecladoLenovo.getPreco());

        //tenta realizar uma compra valida
        tecladoLenovo.venderProduto(2); //stock=46

        //imprime os stocks
          // esperado: lenovo:46, //apple e HP=50

        System.out.println("O stock do " + tecladoLenovo.getNome() + " é: " + tecladoLenovo.getStock());
        System.out.println("O stock do " + tecladoApple.getNome() + " é: " + tecladoApple.getStock());
        System.out.println("O stock do " + tecladoHP.getNome() + " é: " + tecladoHP.getStock());





    }
}
