package Ex04;

public class Circulo {
    public String cor;
    public int raio;

    public Circulo(String cor, int raio) {
        this.cor = cor;
        this.raio = raio;
    }

    public String getCor() {
        return cor;
    }

    public int getRaio() {
        return raio;
    }

    //pi raio2
    public double calculaArea() {
        double areaCirculo = 3.14 * (this.raio * 2);
        return areaCirculo;
    }



}
