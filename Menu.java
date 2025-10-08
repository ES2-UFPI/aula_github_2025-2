import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private String title;
    private List<String> options;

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
        while (op == 0) {
            System.out.println(title + "\n");
            int i = 1;
            for (String option : options) {
                System.out.println(i++ + " - " + option);
            }

            System.out.println("Informe a opcao desejada. ");
            Scanner s = new Scanner(System.in);
            String str = s.nextLine();
            try {
                op = Integer.parseInt(str);
            } catch (NumberFormatException e) {
                op = 0; // Se não for um número, considera inválido
            }

            // Melhoria na mensagem de erro do usuário
            if (op <= 0 || op >= i) {
                System.out.println("\n[ERRO] Opcao invalida! Por favor, digite um numero entre 1 e " + (i - 1) + ".\n");
                op = 0; // Força o loop a rodar novamente
            }
        }
        return op;
    }
}