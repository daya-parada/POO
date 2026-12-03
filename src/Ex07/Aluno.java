package Ex07;

public class Aluno {
    String nome;
    int idade;
    String email;
    String curso;
    double media;

    public Aluno(String nome, int idade, String email, String curso, double media) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
        this.curso = curso;
        this.media = media;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getEmail() {
        return email;
    }

    public String getCurso() {
        return curso;
    }

    public double getMedia() {
        return media;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void setMedia(double media) {
        this.media = media;
    }

    public int felizAniversario() {
        int aniversario = this.idade + 1;
        return aniversario;
    }

    public boolean situacaoAprovacao() {
        if (this.media > 9.5) {
            System.out.println(" Aprovado(a) com média " + this.media);
            return true;
        } else {
            System.out.println(" reprovado com média " + this.media);
            return false;
        }
    }
}
