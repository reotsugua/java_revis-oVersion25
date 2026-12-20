package aula.heranca;

public class HalfPrice extends Ticket{
    public HalfPrice(float price, String movieTitle, AudioType exhibition) {
        super(price, movieTitle, exhibition);
    }

    @Override
    public float ticketPrice() {
        return this.price / 2;
    }
}
