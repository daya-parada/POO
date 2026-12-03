package Ex09;

public class Funcionario {
    String nome;
    String email;
    String departamento;
    double salario;

    public Funcionario(String nome, String email, String departamento, double salario) {
        this.nome = nome;
        this.email = email;
        this.departamento = departamento;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartamento() {
        return departamento;
    }

    public double getSalario() {
        return salario;
    }

    public void setDepartamento() {
        this.departamento = departamento;
    }

    public void aumentarSalario(double taxaAumento) {
        double aumentoPercentagem = (taxaAumento / 100);
        this.salario = this.salario + (this.salario * aumentoPercentagem);
    }
}
