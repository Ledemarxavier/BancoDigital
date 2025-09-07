package model;

public class ContaCorrente extends Conta {
    private double chequeEspecial;

    public ContaCorrente(int agencia, int numero, Cliente cliente, double chequeEspecial) {
        super(agencia, numero, cliente);
        this.chequeEspecial = chequeEspecial;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= (getSaldo() + chequeEspecial)) {
            setSaldo(getSaldo() - valor);
        } else {
            System.out.println("Saldo insuficiente!");
        }
    }

    @Override
    public void depositar(double valor) {
        setSaldo(getSaldo() + valor);
    }

    @Override
    public void transferir(double valor, Conta destino) {
        this.sacar(valor);
        destino.depositar(valor);
    }
}