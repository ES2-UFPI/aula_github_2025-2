import java.util.ArrayList;
import java.util.List;

public class Conta {
    private int numero;
    private double saldo;
    private List<Operacao> operacoes;

    public Conta(int numero) {
        this.numero = numero;
        this.saldo = 0.0;
        this.operacoes = new ArrayList<>();
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public List<Operacao> getOperacoes() {
        return operacoes;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            operacoes.add(new Operacao("deposito", valor));
        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            operacoes.add(new Operacao("saque", -valor));
            return true;
        }
        return false;
    }
}
