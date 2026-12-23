package aula.usuarios.heranca2;

public class Attendant extends User{
    private float cashier;
    public Attendant(String name, String email, String password) {
        super(name, email, password, false);
        this.cashier = 0.0f;
    }

    public void receivePayments(float value){
        if (value <= 0) throw new IllegalArgumentException("Valor inválido!");
        setCashier(this.cashier += value);
    }

    public void closeCashRegister(){
        System.out.println("Fechando o caixa...");
    }

    private void setCashier(float cashier) {
        this.cashier = cashier;
    }
}
