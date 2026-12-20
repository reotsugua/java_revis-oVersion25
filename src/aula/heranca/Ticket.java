package aula.heranca;



public abstract class Ticket {
    protected float price;
    protected String movieTitle;
    protected AudioType exhibition;

    public Ticket(float price, String movieTitle, AudioType exhibition) {
        if (price < 0 ) throw new IllegalArgumentException("Preço inválido!");
        if (movieTitle == null || movieTitle.isBlank()) throw new IllegalArgumentException("Nome do Filme inválido!");

        this.price = price;
        this.movieTitle = movieTitle;
        this.exhibition = exhibition;
    }

    public abstract float ticketPrice();
}
