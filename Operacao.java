import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Operacao {
    private String tipo;
    private double valor;
    private Date data;
    private List<Cartao> cartoes;

    public Operacao(String tipo, double valor) {
        this.tipo = tipo;
        this.valor = valor;
        this.data = new Date();
        this.cartoes = new ArrayList<>();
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
    public void solicitarCartao() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n===== SOLICITAÇÃO DE CARTÃO =====");
        System.out.print("Digite seu nome completo: ");
        String nome = sc.nextLine();

        System.out.print("Digite seu CPF: ");
        String cpf = sc.nextLine();

        System.out.print("Escolha o tipo de cartão (Crédito / Débito): ");
        String tipo = sc.nextLine();

        Cartao cartao = new Cartao(nome, cpf, tipo);
        cartoes.add(cartao);

        System.out.println("\nSolicitação enviada com sucesso!");
        System.out.println("Titular: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Tipo de Cartão: " + tipo);
        System.out.println("Seu cartão será enviado em até 10 dias úteis.\n");
        
    }
}
