public class CuentaBancaria {
    private String titular;
    private String nombreBanco;
    private double saldo;

    public CuentaBancaria(String titular, double saldo, String nombreBanco) {
        this.titular = titular;
        this.nombreBanco = nombreBanco;
        this.saldo = saldo;

    }

    public CuentaBancaria() {
    }

    public CuentaBancaria(String nombreBanco, String titular) {
        this.nombreBanco = nombreBanco;
        this.titular = titular;
        this.saldo = 100;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getNombreBanco() {
        return nombreBanco;
    }

    public void setNombreBanco(String nombreBanco) {
        this.nombreBanco = nombreBanco;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public void depositar(double valor) {
        this.saldo += valor;
    }
    public void retirar(double valor){
        this.saldo -= valor;
    }

    @Override
    public String toString() {
        return "Saldo de " +this.titular+
                " (" + this.nombreBanco +
                ") :" +this.saldo+ "€";
    }
}
