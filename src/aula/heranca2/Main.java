package aula.heranca2;

import aula.heranca.AudioType;
import aula.heranca.FamilyPrice;
import aula.heranca.HalfPrice;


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
