import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static List<Conta> contas = new ArrayList<>();
    private static int numeroConta = 1;

    public static void main(String[] args) {
        Menu mainMenu = new Menu("Menu Principal", Arrays.asList("Conta", "Cliente", "Operacoes", "Sair"));
        int op;
        do {
            op = mainMenu.getSelection();
            switch (op) {
                case 1:
                    menuConta();
                    break;
                case 2:
                    System.out.println("Cliente selecionado");
                    break;
                case 3:
                    System.out.println("Operacoes selecionado");
                    break;
            }
        } while (op != 4);
        System.out.println("Fim");
    }

    public static void menuConta() {
        Menu menuConta = new Menu("Menu Conta", Arrays.asList("Criar Conta", "Listar Contas", "Voltar"));
        int op;
        do {
            op = menuConta.getSelection();
            switch (op) {
                case 1:
                    criarConta();
                    break;
                case 2:
                    listarContas();
                    break;
            }
        } while (op != 3);
    }

    public static void criarConta() {
        Conta conta = new Conta(numeroConta++);
        contas.add(conta);
        System.out.println("Conta " + conta.getNumero() + " criada com sucesso!");
    }

    public static void listarContas() {
        System.out.println("\n--- Lista de Contas ---");
        for (Conta conta : contas) {
            System.out.println("Conta: " + conta.getNumero() + " | Saldo: " + conta.getSaldo());
        }
        System.out.println("-----------------------\n");
    }
}
