import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String operacao = scanner.nextLine();

        // A validacao deve ser exata, respeitando maiusculas e minusculas.
        // Compare a entrada com os tres codigos permitidos.
        boolean operacaoValida = false;

        // TODO: atualize a variavel operacaoValida para true se a operacao for DEPOSITO, SAQUE ou TRANSFERENCIA.
//        switch (operacao) {
//            case "DEPOSITO", "TRANSFERENCIA", "SAQUE" -> operacaoValida = true;
//        }





        System.out.println(operacaoValida ? "VALID" : "INVALID");

        scanner.close();
    }
}
