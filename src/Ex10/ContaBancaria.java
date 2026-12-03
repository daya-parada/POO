package Ex10;

public class ContaBancaria {
    String IBAN;
    String titular;
    double saldo = 0;

    public ContaBancaria(String IBAN, String titular) {
        this.IBAN = IBAN;
        this.titular = titular;
    }

    public void depositar(double valorDoDeposito){
        this.saldo = this.saldo + valorDoDeposito;
        System.out.println(valorDoDeposito + " euros depositados na conta " + this.IBAN);
    }

    public void levantar(double valorDoLevantamento){
        if (this.saldo > valorDoLevantamento) {
            this.saldo = this.saldo - valorDoLevantamento;
            System.out.println(valorDoLevantamento + " euros levantados na conta " + this.IBAN);
        } else {
            System.out.println("Saldo insuficiente na conta " + this.IBAN);
        }
    }

    public void transferencia(String contaDestino, double valorTransferencia){
        if (this.saldo > valorTransferencia) {
            this.saldo = this.saldo - valorTransferencia;
            System.out.println(valorTransferencia + " euros transferidos para a conta " + contaDestino);
        } else {
            System.out.println("Saldo insuficiente na conta " + this.IBAN);
            System.out.println("A transferencia de " + valorTransferencia + " euros transferidos para a conta " + contaDestino + " foi recusada.");
        }
    }




}
