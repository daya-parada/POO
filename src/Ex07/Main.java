package Ex07;

public class Main {
    public static void main(String[] args) {

    Aluno emily = new Aluno("Emily", 33, "emily@email.com","Software Developer",20 );
    Aluno malAluno = new Aluno("Nemo", 35, "nemo@email.com", "Software Developer", 5);


    System.out.print(emily.getNome());
    emily.situacaoAprovacao();

    System.out.print(malAluno.getNome());
    malAluno.situacaoAprovacao();

    }
}
