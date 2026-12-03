package Ex09;

public class Main {
    public static void main(String[] args) {

        Funcionario mariaDoRH = new Funcionario("Maria","maria@email.com", "RH", 1500.00);
        Funcionario joaoDaRecepcao = new Funcionario("Joao", "joao@email.com", "Atendimento ao Cliente", 1400.00);

        //imprime todos os atributos do funcionario
        System.out.println("Nome:" + mariaDoRH.getNome());
        System.out.println("email: " + mariaDoRH.getEmail());
        System.out.println("Departamento: " + mariaDoRH.getDepartamento());
        System.out.println("Salário: " + mariaDoRH.getSalario());

        //aumenta o salario
        mariaDoRH.aumentarSalario(15);

        //imprime todos os atributos do funcionario
        System.out.println("");
        System.out.println("Nome: " + mariaDoRH.getNome());
        System.out.println("email: " + mariaDoRH.getEmail());
        System.out.println("Departamento: " + mariaDoRH.getDepartamento());
        System.out.println("Salário: " + mariaDoRH.getSalario());
    }
}
