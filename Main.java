import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		List<Cliente> clientes = new ArrayList<>();

		Menu mainMenu =  new Menu("Menu Principal", Arrays.asList("Conta", "Cliente", "Operacoes", "Sair"));
		
		boolean running = true;
		while(running) {
			int selection = mainMenu.getSelection();
			switch (selection) {
				case 1:
					System.out.println("Funcionalidade de Conta não implementada.");
					break;
				case 2:
					handleClienteMenu(scanner, clientes);
					break;
				case 3:
					System.out.println("Funcionalidade de Operações não implementada.");
					break;
				case 4:
					running = false;
					break;
				default:
					System.out.println("Opção inválida.");
			}
		}
		System.out.println("Fim");
		scanner.close();
	}

	private static void handleClienteMenu(Scanner scanner, List<Cliente> clientes) {
		Menu clienteMenu = new Menu("Menu Cliente", Arrays.asList("Cadastrar Cliente", "Listar Clientes", "Voltar"));
		boolean back = false;
		while(!back) {
			int selection = clienteMenu.getSelection();
			switch (selection) {
				case 1:
					clientes.add(cadastrarCliente(scanner));
					System.out.println("Cliente cadastrado com sucesso!");
					break;
				case 2:
					listarClientes(clientes);
					break;
				case 3:
					back = true;
					break;
				default:
					System.out.println("Opção inválida.");
			}
		}
	}

	private static Cliente cadastrarCliente(Scanner scanner) {
		System.out.println("--- Cadastro de Cliente ---");
		System.out.print("Nome: ");
		String nome = scanner.nextLine();
		System.out.print("Sobrenome: ");
		String sobrenome = scanner.nextLine();
		
		LocalDate dataNascimento = null;
		while (dataNascimento == null) {
			System.out.print("Data de Nascimento (dd/MM/yyyy): ");
			String dataStr = scanner.nextLine();
			try {
				dataNascimento = LocalDate.parse(dataStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
			} catch (DateTimeParseException e) {
				System.out.println("Formato de data inválido. Tente novamente.");
			}
		}

		System.out.print("CPF: ");
		String cpf = scanner.nextLine();
		System.out.print("Renda Mensal: ");
		double rendaMensal = scanner.nextDouble();
		scanner.nextLine(); // Consumir nova linha
		System.out.print("Cidade: ");
		String cidade = scanner.nextLine();
		System.out.print("Estado: ");
		String estado = scanner.nextLine();
		System.out.print("Telefone: ");
		String telefone = scanner.nextLine();

		return new Cliente(nome, sobrenome, dataNascimento, cpf, rendaMensal, cidade, estado, telefone);
	}

	private static void listarClientes(List<Cliente> clientes) {
		System.out.println("--- Lista de Clientes ---");
		if (clientes.isEmpty()) {
			System.out.println("Nenhum cliente cadastrado.");
		} else {
			for (int i = 0; i < clientes.size(); i++) {
				System.out.println("\n--- Cliente " + (i + 1) + " ---");
				System.out.println(clientes.get(i));
			}
		}
	}
}