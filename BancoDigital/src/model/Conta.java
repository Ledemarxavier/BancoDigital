package model;

public abstract class Conta {
    private int agencia;
    private int numero;
    private double saldo;
    private Cliente cliente;

    // Construtor
    public Conta(int agencia, int numero, Cliente cliente) {
        this.agencia = agencia;
        this.numero = numero;
        this.cliente = cliente;
    }

    // Métodos getters e setters
    public int getAgencia() { return agencia; }
    public int getNumero() { return numero; }
    public double getSaldo() { return saldo; }
    public Cliente getCliente() { return cliente; }
    protected void setSaldo(double saldo) { this.saldo = saldo; }

    // Métodos abstratos (para polimorfismo)
    public abstract void sacar(double valor);
    public abstract void depositar(double valor);
    public abstract void transferir(double valor, Conta destino);

    // Método concreto
    public void imprimirExtrato() {
        System.out.println("Titular: " + cliente.getNome());
        System.out.println("Agência: " + agencia);
        System.out.println("Número: " + numero);
        System.out.println("Saldo: " + saldo);
    }
}