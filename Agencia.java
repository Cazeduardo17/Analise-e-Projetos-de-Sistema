import java.util.ArrayList;

public class Agencia {
    private int numero;
    private String nome;
    private String endereco;
    private ArrayList<Conta> contas = new ArrayList<>();

    public Agencia(int numero, String nome, String endereco) {
        this.numero = numero;
        this.nome = nome;
        this.endereco = endereco;
    }

    public int getNumero() { return numero; }
    public ArrayList<Conta> getContas() { return contas; }

    public Conta adicionarConta(Titular titular) {
        int numeroConta = contas.size() + 1;
        Conta conta = new Conta(numeroConta, this, titular);
        contas.add(conta);
        return conta;
    }

    public Conta buscarConta(int numero) {
        for (Conta c : contas) {
            if (c.getNumero() == numero) return c;
        }
        throw new RuntimeException("Conta não encontrada!");
    }

    public void removerConta(int numero) {
        Conta c = buscarConta(numero);
        contas.remove(c);
    }

    @Override
    public String toString() {
        return "Agência " + numero + " - " + nome;
    }
}