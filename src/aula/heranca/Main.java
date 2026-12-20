package aula.heranca;
/*
 * 1. Crie uma hierarquia de classes para tratar os tipos de ingresso comercializados em um cinema.
 * O ingresso deve ter valor, nome do filme e informar se é dublado ou legendado.
 * A partir dele, devem existir os tipos Meia entrada e Ingresso família.
 * Cada ingresso deve ter um método que retorna o valor real (baseado no valor inicial):
 * - Meia entrada: metade do valor.
 * - Ingresso família: valor * número de pessoas, com 5% de desconto se houver mais de 3 pessoas.
 */
public class Main {

    public static void main(String[] args) {
        HalfPrice meiaEntrada = new HalfPrice(50.0f, "Esqueceram de mim", AudioType.DUBBED);
        FamilyPrice ingrassoFamilia = new FamilyPrice(2, 50f, "Esqueceram de mim", AudioType.SUBTITLED);

        float teste = meiaEntrada.ticketPrice();
        float teste2 = ingrassoFamilia.ticketPrice();

        System.out.printf("====== Valores ====== \n" +
                "Meia-entrada: R$%.2f \n" +
                "Ingresso Família: R$%.2f \n", teste, teste2);


    }
}
