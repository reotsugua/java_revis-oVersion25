package aula.usuarios.heranca2;

public class Seller extends User{
    private int sales;
    public Seller(String name, String email, String password) {
        super(name,email,password, false);
        this.sales = 0;
    }

    public void makeASale(){
        this.sales += 1;
    }

    public void checkSales(){
        System.out.println("Vendas realizadas: " + this.sales);
    }


}
