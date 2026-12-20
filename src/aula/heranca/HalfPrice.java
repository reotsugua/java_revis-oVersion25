package aula.heranca;

public class HalfPrice extends Ticket{
    public HalfPrice(float price, String movieTitle, AudioType exhibition) {
        this.price = setPrice(price);
        this.movieTitle = movieTitle;
        this.exhibition = exhibition;
    }
    private float setPrice(float price) {
        return price / 2;
    }

    public void ticketPrice(){
        System.out.printf("O valor da Meia-entrada é R$%.2f \n", this.price);
    }
}
