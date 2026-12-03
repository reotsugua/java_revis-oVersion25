public class Conta {

    private float saldoCC;
    private float saldoChequeEspecial;
    private float limiteChequeEspecial;
    private boolean usouChEx = false;
    private float utilizadoDoChequeEspecial = 0f;

    private float getSaldoChequeEspecial() {
        return saldoChequeEspecial;
    }

    public void consultarSaldoChequeEspecial(){
        System.out.printf("Saldo Cheque Especial R$%.2f \n", getSaldoChequeEspecial());
    }


    private void setSaldoChequeEspecial(float saldoChequeEspecial) {
        this.saldoChequeEspecial = saldoChequeEspecial;
    }

    private boolean isUsouChEx() {
        return usouChEx;
    }


    private void setUsouChEx(boolean usouChEx) {
        this.usouChEx = usouChEx;
    }

    public float getLimiteChequeEspecial() {
        return this.limiteChequeEspecial;
    }

    private void setLimiteChequeEspecial(float limiteAtribuido) {
        this.limiteChequeEspecial = limiteAtribuido;
    }

    public void criarConta(float deposito){
        depositar(deposito);
        if (deposito <= 500f) {
            setLimiteChequeEspecial(50f);
            setSaldoChequeEspecial(50f);
        };
        float metadeDeposito = deposito * 0.5f;
        if (deposito > 500f) {
            setLimiteChequeEspecial(metadeDeposito);
            setSaldoChequeEspecial(metadeDeposito);
        }
    }



    public void consultarSaldo(){
        System.out.printf("##### SALDO ##### \n" +
                "Conta Corrente R$%.2f \n" +
                "Cheque Especial R$%.2f \n" +
                "---------------------- \n" +
                "Total          R$%.2f \n",
                getSaldoCC(), getSaldoChequeEspecial(), getSaldoTotal());
    }

    private void depositarNoSaldoCC (float valor){
        setSaldoCC(getSaldoCC() + valor);
    }


    public void depositar(float valor){
        if (valor <= 0) {
            System.out.println("Não é possivel depositar valores negativos");
            return;
        };
        float controleValor;
        float diferencaChequeEspecial = getLimiteChequeEspecial() - getSaldoChequeEspecial();
        if (diferencaChequeEspecial > 0) {
            if (valor <= diferencaChequeEspecial) {
                setSaldoChequeEspecial(getSaldoChequeEspecial()+valor);
            } else {
                setSaldoChequeEspecial(getSaldoChequeEspecial()+diferencaChequeEspecial);
                controleValor = valor - diferencaChequeEspecial;
                depositarNoSaldoCC(controleValor);
            }
        }
        if (diferencaChequeEspecial == 0) {
            depositarNoSaldoCC(valor);
        }
        cobrarTaxaChEx();
}

    public void sacarDinheiro(float valorSaque){
        if (debitarEmConta(valorSaque)) System.out.println("sacou R$ " + valorSaque);
    }



    public void pagarUmBoleto(float valorBoleto){
        if (debitarEmConta(valorBoleto)) System.out.println("Boleto Pago");

    }

    public void usouLimiteChEx(){
        if (isUsouChEx()) System.out.println("Cheque foi usado");
        else System.out.println("Cheque especial não foi usado");
    }

    private void cobrarTaxaChEx(){
        float taxaChEx = 0.2f * this.utilizadoDoChequeEspecial;
        if (isUsouChEx() && getSaldoTotal() >= taxaChEx) {
            setUsouChEx(false);
            this.utilizadoDoChequeEspecial = 0f;
            debitarEmConta(taxaChEx);
            System.out.printf("Cheque especial foi compensado da sua conta, no valor de R$%.2f \n", taxaChEx);
        }
    }

    private boolean debitarEmConta(float valor){
        if (getSaldoTotal() < valor) {
            System.out.printf("Você não possui saldo. \n Saldo: R$%.2f", getSaldoTotal());
            return false;
        } else {
            if (getSaldoCC() < valor) {
                setUsouChEx(true);
                float debito = valor - getSaldoCC();
                setSaldoCC(0);
                this.utilizadoDoChequeEspecial += debito;
                setSaldoChequeEspecial(getSaldoChequeEspecial() - debito);
            } else {
                setSaldoCC(getSaldoCC() - valor);
            }
            return true;
        }

    }

    private float getSaldoTotal() {
        return this.saldoCC + this.saldoChequeEspecial;
    }

    private float getSaldoCC() {
        return saldoCC;
    }

    private void setSaldoCC(float saldoCC) {
        this.saldoCC = saldoCC;
    }

}
