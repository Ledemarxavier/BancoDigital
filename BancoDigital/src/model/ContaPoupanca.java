package model;

public class ContaPoupanca extends Conta {
    private double rendimento;

    public ContaPoupanca(int agencia, int numero, Cliente cliente, double rendimento) {
        super(agencia, numero, cliente);
        this.rendimento = rendimento;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= getSaldo()) {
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

    public void aplicarRendimento() {
        setSaldo(getSaldo() * (1 + rendimento));
    }
}