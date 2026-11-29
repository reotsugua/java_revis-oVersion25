import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe um número inicial: ");
        int nInicial = scanner.nextInt();
        int nProximo;

        do {
            System.out.println("Descubra o número que estou pensando: ");
            nProximo = scanner.nextInt();

        } while (nProximo % nInicial == 0);

        System.out.println("Parabéns!!! Você acertou! =)");


        scanner.close();
    }
}
