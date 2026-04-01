public class Conta {
    private int numero;
    private Agencia agencia;
    private Titular titular;
    private double saldo;

    public Conta(int numero, Agencia agencia, Titular titular) {
        this.numero = numero;
        this.agencia = agencia;
        this.titular = titular;
        this.saldo = 0;
    }

    public int getNumero() { return numero; }
    public double getSaldo() { return saldo; }
    public Titular getTitular() { return titular; }

    public void depositar(double valor) {
        if (valor <= 0) throw new IllegalArgumentException("Valor inválido!");
        saldo += valor;
    }

    public void sacar(double valor) {
        if (valor <= 0) throw new IllegalArgumentException("Valor inválido!");
        if (saldo < valor) throw new RuntimeException("Saldo insuficiente!");
        saldo -= valor;
    }

    public void transferir(double valor, Conta destino) {
        this.sacar(valor);
        destino.depositar(valor);
    }

    @Override
    public String toString() {
        return "Conta: " + numero + " | Saldo: " + saldo + " | Titular: " + titular.getNome();
    }
}