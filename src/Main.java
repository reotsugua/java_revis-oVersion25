import java.time.LocalDate;
import java.time.Period;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Quantas posições você quer o seu vetor?  ");
        int tamanhoVetor = scanner.nextInt();
        int[] numeros = new int[tamanhoVetor];
        Arrays.fill(numeros, 0);
        boolean controle = true;
        int escolhaNumero;
        int escolhaPosicao;

        do {
            System.out.printf("##### MENU ##### \n" +
                    "1. ADD \n" +
                    "2. REMOVER \n" +
                    "3. ORDENAR \n" +
                    "4. SAIR \n");
            int opcao = scanner.nextInt();
            switch (opcao){
                case 1 -> {
                    System.out.println("Digite o número para add: ");
                    escolhaNumero = scanner.nextInt();
                    System.out.println("Em qual posição? ");
                    escolhaPosicao = scanner.nextInt();
                    numeros[escolhaPosicao] = escolhaNumero;
                    for (int n: numeros){
                        System.out.printf("%d ", n);
                    }
                    System.out.println(" ");
                }
                case 2 -> {
                    System.out.println("Digite a posição que quer remover o número: ");
                    escolhaPosicao = scanner.nextInt();
                    numeros[escolhaPosicao] = 0;
                    for (int n: numeros){
                        System.out.printf("%d ", n);
                    }
                    System.out.println(" ");
                }
                case 3 -> {
                    System.out.println("Ordenando...");
                    Arrays.sort(numeros);
                    for (int n: numeros){
                        System.out.printf("%d ", n);
                    }
                    System.out.println(" ");
                }
                case 4 -> {
                    System.out.println("Saindo...");
                    controle = false;

                }
            }
        } while (controle);


        scanner.close();
    }
}
