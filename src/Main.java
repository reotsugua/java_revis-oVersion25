public class Main {
    public static void main(String[] args) {
        Conta c1 = new Conta();
        c1.criarConta(550);
        c1.consultarSaldo();
        c1.sacarDinheiro(650);
        c1.consultarSaldo();
        c1.depositar(-200);
        c1.consultarSaldo();
        c1.depositar(1);
        c1.consultarSaldo();






    }
}
