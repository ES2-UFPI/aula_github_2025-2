import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
	private String title;
	private List<String> options;
	private List<String> extrato;
	private double saldo;

	public Menu(List<String> options) {
		this.title = "Menu";
		this.options = options;
	}

	public Menu(String title, List<String> options) {
		this.title = title;
		this.options = options;
	}

	public int getSelection() {
		int op = 0;
		while (op==0){
			System.out.println(title+"\n");
			int i=1;
			for (String option : options) {
				System.out.println(i++ + " - " + option);
			}

			System.out.println("Informe a opcao desejada. ");
			Scanner s = new Scanner(System.in);
			String str = s.nextLine();
			try {
				op = Integer.parseInt(str);
			}
			catch (NumberFormatException e) {
				op =0;
			}
			if (op>=i){
				System.out.println("Opcao errada!");
				op=0;
			}

		}
		return op;
	}

	public void mostrarExtrato() {
        System.out.println("\n===== EXTRATO BANCÁRIO =====");
        if (extrato.isEmpty()) {
            System.out.println("Nenhuma movimentação realizada.");
        } else {
            for (String operacao : extrato) {
                System.out.println(operacao);
            }
        }
        System.out.println("Saldo atual: " + saldo);
        System.out.println("=============================\n");
    }
}