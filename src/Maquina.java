public class Maquina {
    private boolean pet;
    private int agua;
    private int shampoo;
    private boolean maquinaLimpa;

    public Maquina(){
        this.pet = false;
        this.agua = 0;
        this.shampoo = 0;
        this.maquinaLimpa = true;
    }
    public void darBanhoNoPet(){
        if (!isPet()) {
            System.out.println("é necessário ter um Pet na Máquina");
            return;
        }
        if (getAgua() < 10 || getShampoo() < 2) System.out.println("Não foi possível realizar o banho, falta insumos.");
        else {
            gastarAgua(10);
            gastarShampoo(2);
            setMaquinaLimpa(true);
            System.out.println("Banho finalizado!");
        }
    }
    public void abastecerComAgua(){
        int capacidadeMaxima = 30;
        if (getAgua() + 2 > capacidadeMaxima) {
            System.out.println("Não é necessário bastecer");
        }
        else this.agua = getAgua() + 2;
    }
    public void abastecerComShampoo(){
        int capacidadeMaxima = 10;
        int shampooAtualMaisOShampooNovo = getShampoo() + 2;
        if (shampooAtualMaisOShampooNovo > capacidadeMaxima) {
            System.out.println("Diminua os litros pois ultrapassara a capacida máxima");
        }
        else this.shampoo = shampooAtualMaisOShampooNovo;
    }
    public void verificarNivelDeAgua(){
        System.out.printf("Água: %d L\n", getAgua());
    }
    public void verificarNivelDeShampoo(){
        System.out.printf("Shampoo: %d L\n", getShampoo());
    }
    public void verificarSeTemPetNoBanho(){
        if (isPet()) System.out.println("Tem Pet no banho!");
        else System.out.println("Não tem Pet no banho!");
    }
    public void colocarPetNaMaquina(){
        if (isPet()) System.out.println("Já tem um Pet no banho, aguarde o término.");
        else if (!isMaquinaLimpa()) System.out.println("A Máquina está suja, é nessário limpá-la antes de colcoar novo Pet!");
        else {
            setPet(true);
            setMaquinaLimpa(false);
            System.out.println("Pet foi colocado na Máquina");
        }
    }
    public void retirarPetNaMaquina(){
        if (!isPet()) System.out.println("Não tem Pet na Máquina.");
        else {
            setPet(false);
            System.out.println("Pet foi retirado da Máquina");
        }
    }
    public void limparMaquina(){
        if (isPet()) {
            System.out.println("A Máquina deve estar desocupada pra realizar a limpeza!");
            return;
        }
        if (isMaquinaLimpa()){
            System.out.println("A Máquina já se encontra limpa, vamos economizar água...");
            return;
        }
        if (getAgua() < 3 || getShampoo() < 1) System.out.println("Não foi possível realizar a limpeza, insumos insuficiente.");
        else {
            gastarAgua(3);
            gastarShampoo(1);
            setMaquinaLimpa(true);
            System.out.println("Limpeza finalizada!");
        }

    }
    private void gastarAgua(int litrosAgua) {
        if (litrosAgua > getAgua()) {
            System.out.println("Água insuficiente");
        }
        else {
            this.agua = getAgua() - litrosAgua;
        }
    }
    private void gastarShampoo(int litrosShampoo) {
        if (litrosShampoo > getShampoo()) {
            System.out.println("Shampoo insuficiente");
        }
        else {
            this.shampoo = getShampoo() - litrosShampoo;
        }
    }
    private int getAgua() {
        return agua;
    }
    private int getShampoo() {
        return shampoo;
    }
    private boolean isPet() {
        return pet;
    }
    private void setPet(boolean pet) {
        this.pet = pet;
    }
    private boolean isMaquinaLimpa() {
        return maquinaLimpa;
    }
    private void setMaquinaLimpa(boolean maquinaLimpa) {
        this.maquinaLimpa = maquinaLimpa;
    }
}
