package aula.usuarios.heranca2;

public class Manager extends User{
    public Manager(String name, String email, String password) {
        super(name,email,password, true);
    }

    public void generateFinancialReport(){
        System.out.println("Gerando relatório de vendas...");
    }

    public void checkSales(Seller seller){
        seller.checkSales();
    }

}
