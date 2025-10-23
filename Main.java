import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static List<Conta> contas = new ArrayList<>();
    private static int numeroConta = 1;
    private static Scanner scanner = new Scanner(System.in);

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
        Menu menuOperacoes = new Menu("Menu Operações", Arrays.asList("Depositar", "Sacar", "Guardar Dinheiro", "Resgatar valor Guardado", "Extrato", "Consultar Saldo", "Realizar Transferência", "Voltar"));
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
                    extrato();
                    break;
                case 6:
                    ConsultarSaldo();
                    break;
                case 7:
                    realizarTransferencia();
                    break;
            }
        } while (op != 8);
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
            System.out.println("--------------------------\n");
        } else {
            System.out.println("Conta não encontrada!");
        }
    }

    public static void ConsultarSaldo() {
        System.out.print("Digite o número da conta: ");
        int numero = scanner.nextInt();
        Conta conta = findContaByNumero(numero);
        if (conta != null) {
            System.out.println("Saldo atual da conta " + conta.getNumero() + ": " + conta.getSaldo());
            System.out.println("Saldo separado: " + conta.getSaldoSeparado());
            System.out.println("Saldo total (saldo + saldo separado): " + (conta.getSaldo() + conta.getSaldoSeparado()));
        } else {
            System.out.println("Conta não encontrada!");
        }
    }

    public static void guardar() {
        System.out.print("Digite o número da conta: ");
        int numero = scanner.nextInt();
        Conta conta = findContaByNumero(numero);
        if (conta != null) {
            System.out.print("Digite o valor a separar (guardar): ");
            double valor = scanner.nextDouble();
            boolean sucesso = conta.separarSaldo(valor);
            if (sucesso) {
                System.out.println("Valor separado com sucesso!");
            } else {
                System.out.println("Não foi possível separar o valor. Verifique o saldo/valor.");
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
            System.out.print("Digite o valor a resgatar: ");
            double valor = scanner.nextDouble();
            boolean sucesso = conta.resgatarSaldo(valor);
            if (sucesso) {
                System.out.println("Valor resgatado com sucesso!");
            } else {
                System.out.println("Não foi possível resgatar o valor. Verifique o saldo separado/valor.");
            }
        } else {
            System.out.println("Conta não encontrada!");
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

    public static void realizarTransferencia(){
        if(contas.size() > 1) {
            boolean encontrou = false;
            Conta origem = null;
            Conta destino = null;
            Double valor;
            while (!encontrou) {
                System.out.print("Digite o número da conta de origem: ");
                int norigem = scanner.nextInt();

                for (Conta conta : contas) {
                    if (conta.getNumero() == norigem) {
                        origem = conta;
                        encontrou = true;
                        break;
                    }
                }

                if (!encontrou) {
                    System.out.print("Número da conta inexistente.");
                }
            }

            encontrou = false;

            while (!encontrou) {
                System.out.print("Digite o número da conta de destino: ");
                int ndestino = scanner.nextInt();

                for (Conta conta : contas) {
                    if (conta.getNumero() == ndestino) {
                        destino = conta;
                        encontrou = true;
                        break;
                    }
                }

                if (!encontrou) {
                    System.out.print("Número da conta inexistente.");
                }
            }

            encontrou = false;

            while (!encontrou) {
                System.out.print("Digite o valor de transferência: ");
                valor = scanner.nextDouble();

                if (origem.getSaldo() >= valor) {
                    origem.sacar(valor);
                    destino.depositar(valor);
                    encontrou = true;

                    System.out.println("Transferencia no valor de " + valor + " realizada com sucesso da conta " + origem.getNumero() + " para a conta " + destino.getNumero());

                } else {
                    System.out.println("Saldo da conta de origem insuficiente!");

                }
            }
        }else{
            System.out.println("Número insuficiente de contas para a transferencia! Crie mais contas.");
        }
    }
}