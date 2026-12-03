package Ex04;

public class Main {
    public static void main(String[] args) {

        Circulo meuCirculo = new Circulo("branco", 5);
        Circulo meuOutroCirculo = new Circulo("rosa", 6);

        System.out.println("A area do círculo " + meuCirculo.getCor() + " é: " + meuCirculo.calculaArea());
        System.out.println("A area do círculo " + meuOutroCirculo.getCor() + " é: " + meuOutroCirculo.calculaArea());

        if (meuCirculo.getRaio() > meuOutroCirculo.getRaio()) {
            System.out.println("O círculo " + meuCirculo.getCor() + " é o maior círculo");
        } else {
            System.out.println("O círculo " + meuOutroCirculo.getCor() + " é o maior círculo");
        }

    }
}
