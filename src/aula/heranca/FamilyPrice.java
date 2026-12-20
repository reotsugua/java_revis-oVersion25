package aula.heranca;

public class FamilyPrice extends Ticket{
    private final int numberPeoples;

    public FamilyPrice(int numberPeoples, float price, String movieTitle, AudioType exhibition) {
        super(price, movieTitle, exhibition);
        if (numberPeoples < 1) throw new IllegalArgumentException("Número de pessoas inválido!");
        this.numberPeoples = numberPeoples;
    }

    @Override
    public float ticketPrice() {
        float ticketPrice = (this.price * this.numberPeoples);

        if (this.numberPeoples > 3) ticketPrice *= 0.95f;

        return ticketPrice;
    }
}
