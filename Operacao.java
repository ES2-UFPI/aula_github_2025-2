import java.util.Date;

public class Operacao {
    private String tipo;
    private double valor;
    private Date data;

    public Operacao(String tipo, double valor) {
        this.tipo = tipo;
        this.valor = valor;
        this.data = new Date();
    }

    public String getTipo() {
        return tipo;
    }

    public double getValor() {
        return valor;
    }

    public Date getData() {
        return data;
    }

    @Override
    public String toString() {
        return "Operacao [data=" + data + ", tipo=" + tipo + ", valor=" + valor + "]";
    }

    public double consultarSaldo() {
        return valor;
    }
}
