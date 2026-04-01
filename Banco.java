import java.util.ArrayList;

public class Banco {
    private String nome;
    private ArrayList<Agencia> agencias = new ArrayList<>();

    public Banco(String nome) {
        this.nome = nome;
    }

    public String getNome() { return nome; }
    public ArrayList<Agencia> getAgencias() { return agencias; }

    public Agencia adicionarAgencia(String nome, String endereco) {
        int numero = agencias.size() + 1;
        Agencia ag = new Agencia(numero, nome, endereco);
        agencias.add(ag);
        return ag;
    }

    public Agencia buscarAgencia(int numero) {
        for (Agencia a : agencias) {
            if (a.getNumero() == numero) return a;
        }
        throw new RuntimeException("Agência não encontrada!");
    }

    public void removerAgencia(int numero) {
        Agencia a = buscarAgencia(numero);
        agencias.remove(a);
    }

    @Override
    public String toString() {
        return "Banco: " + nome;
    }
}