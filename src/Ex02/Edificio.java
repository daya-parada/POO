package Ex02;

public class Edificio {
    private String nome;
    private String rua;
    private String cidade;
    private String corDaFachada;
    private int numeroDeAndares;
    private boolean garagem = true; //true se tem garagem


    public Edificio(String nome, String rua, String cidade, String corDaFachada, int numeroDeAndares, boolean garagem){
        this.nome = nome;
        this.rua = rua;
        this.cidade = cidade;
        this.corDaFachada = corDaFachada;
        this.numeroDeAndares = numeroDeAndares;
        this.garagem = garagem;

    }
    public String getNome() {
        return this.nome;
    }

    public String getRua() {
        return this.rua;
    }

    public String getCidade() {
        return this.cidade;
    }

    public String getCorDaFachada() {
        return this.corDaFachada;
    }

    public int getNumeroDeAndares() {
        return this.numeroDeAndares;
    }

    public boolean getGaragem() {
        return this.garagem;
    }

    public void setCorDaFachada(String corDaFachada) {
        this.corDaFachada = corDaFachada;
    }
}