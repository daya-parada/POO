package Ex08;

public class Produto {
    String nome;
    double preco;
    int stock = 0;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getStock() {
        return stock;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int adquireStock(int quantidadeStock){
        int stock = this.stock += quantidadeStock;
        System.out.println("O stock atual do produto "+ this.nome + " é: " + + stock);
        return stock;
    }


    public void venderProduto(int quantidadePedida){
        if (this.stock > quantidadePedida) {
            this.stock = this.stock - quantidadePedida;
            System.out.print("Venda concluída! ");
            System.out.println("Foram comprados " + quantidadePedida + " produtos " + this.nome);
        } else {
            System.out.println("Não ha produtos em stock para realizar esta venda");
        }

    }




}
