import java.util.Scanner;

public class Main {
    private final static Scanner scanner = new Scanner(System.in);
    private final static Maquina petMachine = new Maquina();
    public static void main(String[] args) {
        int option = -1;

        do {
            System.out.print("=== Escolha uma das Opções: ===\n" +
                    "1 - Dar banho no Pet\n" +
                    "2 - Abastecer máquina com Água\n" +
                    "3 - Abastecer máquina com Shampoo\n" +
                    "4 - Verificar água na máquina\n" +
                    "5 - Verificar shampoo na máquina\n" +
                    "6 - Verificar se tem pet no banho\n" +
                    "7 - Colocar pet na máquina\n" +
                    "8 - Retirar pet na máquina\n" +
                    "9 - Limpar máquina\n" +
                    "0 - Sair\n");

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> petMachine.darBanhoNoPet();
                case 2 -> petMachine.abastecerComAgua();
                case 3 -> petMachine.abastecerComShampoo();
                case 4 -> petMachine.verificarNivelDeAgua();
                case 5 -> petMachine.verificarNivelDeShampoo();
                case 6 -> petMachine.verificarSeTemPetNoBanho();
                case 7 -> petMachine.colocarPetNaMaquina();
                case 8 -> petMachine.retirarPetNaMaquina();
                case 9 -> petMachine.limparMaquina();
                case 0 -> System.out.println("Encerrando o programa...");
                default -> System.out.println("Opção Inválida!");
            }
        } while (option != 0);
    }
}
