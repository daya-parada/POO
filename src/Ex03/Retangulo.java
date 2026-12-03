package Ex03;

import javax.print.DocFlavor;

public class Retangulo {
    public String nome;
    public String cor;
    public int largura;
    public int altura;

    public Retangulo(String nome, String cor, int largura, int altura) {
        this.nome = nome;
        this.cor = cor;
        this.largura = largura;
        this.altura = altura;
    }

    public String getNome() {
        return nome;
    }

    public String getCor() {
        return cor;
    }

    public int getLargura() {
        return largura;
    }

    public int getAltura() {
        return altura;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setLargura(int largura) {
        this.largura = largura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public int calculaArea() {
        int areaRetangulo = this.altura * this.largura;
        return areaRetangulo;
    }

    public int calculaPerimetro() {
        int perimetroRetangulo = this.altura *2 + this.largura*2;
        return perimetroRetangulo;
    }

}
