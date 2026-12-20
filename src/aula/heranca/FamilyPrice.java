package aula.heranca;

public class FamilyPrice extends Ticket{
    int numberPeoples;

    public FamilyPrice(int numberPeoples, float price, String movieTitle, AudioType exhibition) {
        this.numberPeoples = numberPeoples;
        this.price = setPrice(price, numberPeoples);
        this.movieTitle = movieTitle;
        this.exhibition = exhibition;
    }

    private float setPrice(float price, int numberPeoples) {
        float ticketPrice;
        if (numberPeoples > 3) {
            ticketPrice = (price * numberPeoples) * 0.95f;
        } else {
            ticketPrice = (price * numberPeoples);
        }

        return ticketPrice;
    }
    public void ticketPrice(){
        System.out.printf("O valor do Ingresso Família é R$%.2f", this.price);
    }
}
