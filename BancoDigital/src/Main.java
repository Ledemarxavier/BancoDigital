import model.*;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco("Digital");

        Cliente cliente1 = new Cliente();
        cliente1.setNome("João");

        Conta cc = new ContaCorrente(123, 1, cliente1, 1000);
        Conta poupanca = new ContaPoupanca(123, 2, cliente1, 0.01);

        banco.adicionarConta(cc);
        banco.adicionarConta(poupanca);

        cc.depositar(1000);
        cc.transferir(500, poupanca);

        banco.listarContas();
    }
}