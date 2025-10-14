import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static List<Conta> contas = new ArrayList<>();
    private static int numeroConta = 1;
    private static final Scanner scanner = new Scanner(System.in);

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
                    menuOperacoes();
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

    public static void menuOperacoes() {
        Menu menuOperacoes = new Menu("Menu Operações", Arrays.asList(
                "Depositar",
                "Sacar",
                "Guardar Dinheiro",
                "Resgatar Disponíveis",
                "Separar Dinheiro",
                "Liberar Saldo Separado",
                "Extrato",
                "Voltar"
        ));
        int op;
        do {
            op = menuOperacoes.getSelection();
            switch (op) {
                case 1:
                    depositar();
                    break;
                case 2:
                    sacar();
                    break;
                case 3:
                    guardar();
                    break;
                case 4:
                    resgatar();
                    break;
                case 5:
                    separarDinheiro();
                    break;
                case 6:
                    liberarSeparado();
                    break;
                case 7:
                    extrato();
                    break;
            }
        } while (op != 8);
    }

    public static void guardar() {
    System.out.print("Digite o número da conta: ");
    int numero = scanner.nextInt();
        Conta conta = findContaByNumero(numero);
        if (conta != null) {
            System.out.print("Digite o valor a guardar: ");
            double valor = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Digite a data de liberação (yyyy-MM-dd): ");
            String dataStr = scanner.nextLine();
            try {
                java.text.SimpleDateFormat fmt = new java.text.SimpleDateFormat("yyyy-MM-dd");
                java.util.Date dataLib = fmt.parse(dataStr);
                boolean sucesso = conta.guardar(valor, dataLib);
                if (sucesso) {
                    System.out.println("Valor guardado com sucesso até " + dataStr);
                } else {
                    System.out.println("Não foi possível guardar o valor. Verifique saldo/valor.");
                }
            } catch (Exception e) {
                System.out.println("Data inválida. Use o formato yyyy-MM-dd.");
            }
        } else {
            System.out.println("Conta não encontrada!");
        }
    }

    public static void resgatar() {
    System.out.print("Digite o número da conta: ");
    int numero = scanner.nextInt();
        Conta conta = findContaByNumero(numero);
        if (conta != null) {
            double total = conta.resgatarDisponiveis();
            if (total > 0) {
                System.out.println("Resgatado: " + total);
            } else {
                System.out.println("Nenhum valor disponível para resgate no momento.");
            }
        } else {
            System.out.println("Conta não encontrada!");
        }
    }

    public static void sacar() {
    System.out.print("Digite o número da conta: ");
    int numero = scanner.nextInt();
        Conta conta = findContaByNumero(numero);
        if (conta != null) {
            System.out.print("Digite o valor a ser sacado: ");
            double valor = scanner.nextDouble();
            boolean sucesso = conta.sacar(valor);
            if (sucesso) {
                System.out.println("Saque realizado com sucesso!");
            } else {
                System.out.println("Saque não realizado. Verifique saldo/valor.");
            }
        } else {
            System.out.println("Conta não encontrada!");
        }
    }

    public static void depositar() {
    System.out.print("Digite o número da conta: ");
    int numero = scanner.nextInt();
        Conta conta = findContaByNumero(numero);
        if (conta != null) {
            System.out.print("Digite o valor a ser depositado: ");
            double valor = scanner.nextDouble();
            conta.depositar(valor);
            System.out.println("Depósito realizado com sucesso!");
        } else {
            System.out.println("Conta não encontrada!");
        }
    }

    public static void extrato() {
    System.out.print("Digite o número da conta: ");
    int numero = scanner.nextInt();
        Conta conta = findContaByNumero(numero);
        if (conta != null) {
            System.out.println("\n--- Extrato da Conta " + conta.getNumero() + " ---");
            for (Operacao operacao : conta.getOperacoes()) {
                System.out.println(operacao);
            }
            System.out.println("Saldo atual: " + conta.getSaldo());
                System.out.println("Saldo separado: " + conta.getSaldoSeparado());
            System.out.println("--------------------------\n");
        } else {
            System.out.println("Conta não encontrada!");
        }
    }

        public static void separarDinheiro() {
            System.out.print("Digite o número da conta: ");
            int numero = scanner.nextInt();
            Conta conta = findContaByNumero(numero);
            if (conta != null) {
                System.out.print("Digite o valor a separar: ");
                double valor = scanner.nextDouble();
                boolean sucesso = conta.separar(valor);
                if (sucesso) {
                    System.out.println("Valor separado com sucesso!");
                } else {
                    System.out.println("Nao foi possivel separar o valor. Verifique saldo/valor.");
                }
            } else {
                System.out.println("Conta nao encontrada!");
            }
        }

        public static void liberarSeparado() {
            System.out.print("Digite o número da conta: ");
            int numero = scanner.nextInt();
            Conta conta = findContaByNumero(numero);
            if (conta != null) {
                System.out.print("Digite o valor a liberar do saldo separado: ");
                double valor = scanner.nextDouble();
                boolean sucesso = conta.liberarSeparado(valor);
                if (sucesso) {
                    System.out.println("Valor liberado com sucesso!");
                } else {
                    System.out.println("Nao foi possivel liberar o valor. Verifique o saldo separado.");
                }
            } else {
                System.out.println("Conta nao encontrada!");
            }
        }

    private static Conta findContaByNumero(int numero) {
        for (Conta conta : contas) {
            if (conta.getNumero() == numero) {
                return conta;
            }
        }
        return null;
    }
}
