import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Cliente {
    private String nome;
    private String sobrenome;
    private LocalDate dataNascimento;
    private String cpf;
    private double rendaMensal;
    private String cidade;
    private String estado;
    private String telefone;

    public Cliente(String nome, String sobrenome, LocalDate dataNascimento, String cpf, double rendaMensal, String cidade, String estado, String telefone) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
        this.rendaMensal = rendaMensal;
        this.cidade = cidade;
        this.estado = estado;
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("Nome: %s %s\nCPF: %s\nNascimento: %s\nRenda: R$ %.2f\nEndereço: %s, %s\nTelefone: %s",
                nome, sobrenome, cpf, dataNascimento.format(fmt), rendaMensal, cidade, estado, telefone);
    }

    // Getters
    public String getNome() { return nome; }
    public String getSobrenome() { return sobrenome; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public String getCpf() { return cpf; }
    public double getRendaMensal() { return rendaMensal; }
    public String getCidade() { return cidade; }
    public String getEstado() { return estado; }
    public String getTelefone() { return telefone; }
}
