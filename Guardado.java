import java.util.Date;

public class Guardado {
    private double valor;
    private Date dataLiberacao;
    private boolean resgatado;
    private Date dataGuardado;

    public Guardado(double valor, Date dataLiberacao) {
        this.valor = valor;
        this.dataLiberacao = dataLiberacao;
        this.resgatado = false;
        this.dataGuardado = new Date();
    }

    public double getValor() {
        return valor;
    }

    public Date getDataLiberacao() {
        return dataLiberacao;
    }

    public boolean isResgatado() {
        return resgatado;
    }

    public void setResgatado(boolean resgatado) {
        this.resgatado = resgatado;
    }

    public Date getDataGuardado() {
        return dataGuardado;
    }

    @Override
    public String toString() {
        return "Guardado [valor=" + valor + ", dataLiberacao=" + dataLiberacao + ", resgatado=" + resgatado + "]";
    }
}
