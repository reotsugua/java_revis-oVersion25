public class Carro {
    private boolean ligado;
    private int velocidade;
    private Marcha marchaAtual;
    private Direcao direcaoAtual;
    public Carro() {
        this.ligado = false;
        this.velocidade = 0;
        this.marchaAtual = Marcha.N;
    }
    public void ligar() {
        if (this.ligado) {
            System.out.println("O carro já está ligado!");
        } else {
            this.ligado = true;
            System.out.print("Ligando carro... \nCarro ligado!\n");
        }
    }
    public void desligar() {
        if (!this.ligado) {
            System.out.printf("o Carro já se encontra desligado!");
        } else if (this.marchaAtual == Marcha.N && this.velocidade == 0 && this.ligado) {
            this.ligado = false;
            System.out.println("Veículo desligado!");
        } else {
            System.out.println("O veículo só pode ser desligado se estiver parado!");
        }
    }
    public void acelerar() {
        boolean aumentarVelocidade = true;
        if (!isLigado()) System.out.println("Carro desligado, não executa função.");
        else {
            if (getMarchaAtual() != Marcha.N) {
                if (this.velocidade < 120) {
                    alterarVelocidade(aumentarVelocidade);
                } else System.out.println("Velocidade máxima atingida!");
            } else System.out.println("não é possível acelerar, engate uma marcha");
        }
    }
    public void freiar() {
        boolean diminuirVelocidade = false;
        if (!isLigado()) System.out.println("Carro desligado, não executa função.");
        else {
            if (this.velocidade > 0) {
                alterarVelocidade(diminuirVelocidade);
            } else System.out.println("Não é possível diminuir a velocidade!");
        }
    }
    public void virarVeiculo(Direcao novaDirecao) {
        if (!isLigado()) System.out.println("Carro desligado, não executa função.");
        else {
            setDirecaoAtual(novaDirecao);
        }
    }

    public void trocarMarcha(Marcha novaMarcha) {
        if (!isLigado()) System.out.println("Carro desligado, não executa função.");
        else {
            setMarchaAtual(novaMarcha);
        }
    }
    public void verificarVelocidade(){
        System.out.printf("Velocidade: %d km/h \n", getVelocidade());
    }public void verificarMarcha(){
        System.out.printf("Marcha: %s \n", getMarchaAtual());
    }

    private void definirAlteracao(boolean aumentarOuDiminuir) {
        if (aumentarOuDiminuir) this.velocidade++;
        else this.velocidade--;
    }

//    private void alterarVelocidade(boolean aumentarOuDiminuir) {
//        boolean dentroDoLimiteDaPrimeiraMarcha = getVelocidade() < 20;
//        boolean transicaoPrimeiraPraSegunda = getVelocidade() == 20;
//        boolean dentroDoLimiteDasegundaMarcha = getVelocidade() >= 21 && getVelocidade() < 40;
//        boolean transicaoSegundaPraTerceira = getVelocidade() == 40;
//        boolean dentroDoLimiteDaterceiraMarcha = getVelocidade() >= 41 && getVelocidade() < 60;
//        boolean transicaoTerceiraPraQuarta = getVelocidade() == 60;
//        boolean dentroDoLimiteDaquartaMarcha = getVelocidade() >= 61 && getVelocidade() < 80;
//        boolean transicaoQuartaPraQuinta = getVelocidade() == 80;
//        boolean dentroDoLimiteDaquintaMarcha = getVelocidade() >= 81 && getVelocidade() < 100;
//        boolean transicaoQuintaPraSexta = getVelocidade() == 100;
//        boolean dentroDoLimiteDasextaMarcha = getVelocidade() >= 101 && getVelocidade() <= 120;
//
//        if (dentroDoLimiteDaPrimeiraMarcha) {
//            if (getMarchaAtual() == Marcha.PRIMEIRA) definirAlteracao(aumentarOuDiminuir);
//            else System.out.println("Para transitar nessa velocidade, é necessário estar na Primeira marcha");
//        } else if (transicaoPrimeiraPraSegunda) {
//            if (getMarchaAtual() == Marcha.PRIMEIRA) System.out.println("Para transitar nessa velocidade, é necessário estar na Segunda marcha");
//            else definirAlteracao(aumentarOuDiminuir);
//        } else if (dentroDoLimiteDasegundaMarcha) {
//            if (getMarchaAtual() == Marcha.SEGUNDA) definirAlteracao(aumentarOuDiminuir);
//            else System.out.println("Para transitar nessa velocidade, é necessário estar na Segunda marcha");
//        } else if (transicaoSegundaPraTerceira) {
//            if (getMarchaAtual() == Marcha.SEGUNDA) System.out.println("Para transitar nessa velocidade, é necessário estar na Terceira marcha");
//            else definirAlteracao(aumentarOuDiminuir);
//        } else if (dentroDoLimiteDaterceiraMarcha) {
//            if (getMarchaAtual() == Marcha.TERCEIRA) definirAlteracao(aumentarOuDiminuir);
//            else System.out.println("Para transitar nessa velocidade, é necessário estar na Terceira marcha");
//        } else if (transicaoTerceiraPraQuarta) {
//            if (getMarchaAtual() == Marcha.TERCEIRA) System.out.println("Para transitar nessa velocidade, é necessário estar na Quarta marcha");
//            else definirAlteracao(aumentarOuDiminuir);
//        } else if (dentroDoLimiteDaquartaMarcha) {
//            if (getMarchaAtual() == Marcha.QUARTA) definirAlteracao(aumentarOuDiminuir);
//            else System.out.println("Para transitar nessa velocidade, é necessário estar na Quarta marcha");
//        } else if (transicaoQuartaPraQuinta) {
//            if (getMarchaAtual() == Marcha.QUARTA) System.out.println("Para transitar nessa velocidade, é necessário estar na Quinta marcha");
//            else definirAlteracao(aumentarOuDiminuir);
//        } else if (dentroDoLimiteDaquintaMarcha) {
//            if (getMarchaAtual() == Marcha.QUINTA) definirAlteracao(aumentarOuDiminuir);
//            else System.out.println("Para transitar nessa velocidade, é necessário estar na Quinta marcha");
//        } else if (transicaoQuintaPraSexta) {
//            if (getMarchaAtual() == Marcha.QUINTA) System.out.println("Para transitar nessa velocidade, é necessário estar na Sexta marcha");
//            else definirAlteracao(aumentarOuDiminuir);
//        } else if (dentroDoLimiteDasextaMarcha) {
//            if (getMarchaAtual() == Marcha.SEXTA) definirAlteracao(aumentarOuDiminuir);
//            else System.out.println("Para transitar nessa velocidade, é necessário estar na Sexta marcha");
//        } else {
//            System.out.println("Velocidade fora dos limites permitidos.");
//        }
//    }

    private void alterarVelocidade(boolean aumentarOuDiminuir) {

        int proximaVelocidade = aumentarOuDiminuir
                ? this.velocidade + 1
                : this.velocidade - 1;

        boolean velocidadePermitida = false;

        if (getMarchaAtual() == Marcha.PRIMEIRA) {
            velocidadePermitida = proximaVelocidade >= 0 && proximaVelocidade <= 20;

        } else if (getMarchaAtual() == Marcha.SEGUNDA) {
            velocidadePermitida = proximaVelocidade >= 21 && proximaVelocidade <= 40;

        } else if (getMarchaAtual() == Marcha.TERCEIRA) {
            velocidadePermitida = proximaVelocidade >= 41 && proximaVelocidade <= 60;

        } else if (getMarchaAtual() == Marcha.QUARTA) {
            velocidadePermitida = proximaVelocidade >= 61 && proximaVelocidade <= 80;

        } else if (getMarchaAtual() == Marcha.QUINTA) {
            velocidadePermitida = proximaVelocidade >= 81 && proximaVelocidade <= 100;

        } else if (getMarchaAtual() == Marcha.SEXTA) {
            velocidadePermitida = proximaVelocidade >= 101 && proximaVelocidade <= 120;
        }

        if (velocidadePermitida) {
            this.velocidade = proximaVelocidade;
        } else {
            System.out.println("Velocidade incompatível com a marcha atual!");
        }
    }
    private boolean isLigado() {
        return ligado;
    }

    private int getVelocidade() {
        return velocidade;
    }

    private void setDirecaoAtual(Direcao direcaoAtual) {
        if (this.velocidade >= 1 && this.velocidade <= 40) {
            this.direcaoAtual = direcaoAtual;
        } else {
            if (this.velocidade == 0) System.out.println("Não é possivel mudar de direção com o veículo parado");
            if (this.velocidade > 40)
                System.out.println("Diminua a velocidade abaixo de 40KM/H para conseguir mudar de direção");
        }
    }

    private Marcha getMarchaAtual() {
        return marchaAtual;
    }

    private void setMarchaAtual(Marcha novaMarcha) {
        Marcha[] marchas = {Marcha.N, Marcha.PRIMEIRA, Marcha.SEGUNDA, Marcha.TERCEIRA, Marcha.QUARTA, Marcha.QUINTA, Marcha.SEXTA};
        int indiceNovaMarcha = -1;
        int indiceMarchaAtual;
        int proxima = -1;
        int anterior = -1;
        for (int i = 0; i < marchas.length; i++) {
            if (marchas[i] == novaMarcha) {
                indiceNovaMarcha = i;
            }
            if (marchas[i] == getMarchaAtual()) {
                indiceMarchaAtual = i;
                proxima = indiceMarchaAtual + 1;
                anterior = indiceMarchaAtual - 1;
            }
        }
        if (indiceNovaMarcha == anterior || indiceNovaMarcha == proxima) {
            this.marchaAtual = novaMarcha;
        } else System.out.println("Só é possível trocar para marchas proximas a atual.");
    }
//    private void setMarchaAtual(Marcha novaMarcha) {
//        int indiceNovaMarcha = novaMarcha.ordinal();
//        int indiceMarchaAtual = getMarchaAtual().ordinal();
//
//        int proxima = indiceMarchaAtual + 1;
//        int anterior = indiceMarchaAtual - 1;
//
//        if (indiceNovaMarcha == anterior || indiceNovaMarcha == proxima) {
//            this.marchaAtual = novaMarcha;
//        }
//    }
}