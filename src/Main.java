public class Main {
    public static void main(String[] args) {
        Carro c3 = new Carro();
        c3.ligar();
        c3.trocarMarcha(Marcha.PRIMEIRA);


        for (int i = 0; i < 20; i++) {
            c3.acelerar();
        }

        c3.verificarVelocidade();
        c3.trocarMarcha(Marcha.SEGUNDA);
            c3.acelerar();


        c3.verificarVelocidade();
        c3.freiar();
        c3.freiar();
        c3.verificarVelocidade();



    }
}
