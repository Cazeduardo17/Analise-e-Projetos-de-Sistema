import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Banco> bancos = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1 - Criar banco");
            System.out.println("2 - Listar bancos");
            System.out.println("3 - Selecionar banco");
            System.out.println("0 - Sair");

            int op = sc.nextInt();

            switch (op) {
                case 1:
                    sc.nextLine();
                    System.out.print("Nome do banco: ");
                    String nome = sc.nextLine();
                    bancos.add(new Banco(nome));
                    break;

                case 2:
                    bancos.forEach(System.out::println);
                    break;

                case 3:
                    selecionarBanco();
                    break;

                case 0:
                    System.exit(0);
            }
        }
    }

    static void selecionarBanco() {
        System.out.print("Número do banco (posição): ");
        int i = sc.nextInt();

        if (i < 0 || i >= bancos.size()) return;

        Banco banco = bancos.get(i);

        while (true) {
            System.out.println("\n=== BANCO ===");
            System.out.println("1 - Criar agência");
            System.out.println("2 - Listar agências");
            System.out.println("3 - Selecionar agência");
            System.out.println("0 - Voltar");

            int op = sc.nextInt();

            switch (op) {
                case 1:
                    sc.nextLine();
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Endereço: ");
                    String end = sc.nextLine();
                    banco.adicionarAgencia(nome, end);
                    break;

                case 2:
                    banco.getAgencias().forEach(System.out::println);
                    break;

                case 3:
                    selecionarAgencia(banco);
                    break;

                case 0:
                    return;
            }
        }
    }

    static void selecionarAgencia(Banco banco) {
        System.out.print("Número da agência: ");
        int num = sc.nextInt();

        Agencia ag = banco.buscarAgencia(num);

        while (true) {
            System.out.println("\n=== AGÊNCIA ===");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Listar contas");
            System.out.println("3 - Selecionar conta");
            System.out.println("0 - Voltar");

            int op = sc.nextInt();

            switch (op) {
                case 1:
                    sc.nextLine();
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Endereço: ");
                    String end = sc.nextLine();
                    System.out.print("Telefone: ");
                    String tel = sc.nextLine();

                    Titular t = new Titular(nome, end, tel);
                    ag.adicionarConta(t);
                    break;

                case 2:
                    ag.getContas().forEach(System.out::println);
                    break;

                case 3:
                    selecionarConta(ag);
                    break;

                case 0:
                    return;
            }
        }
    }

    static void selecionarConta(Agencia ag) {
        System.out.print("Número da conta: ");
        int num = sc.nextInt();

        Conta c = ag.buscarConta(num);

        while (true) {
            System.out.println("\n=== CONTA ===");
            System.out.println("1 - Sacar");
            System.out.println("2 - Depositar");
            System.out.println("3 - Transferir");
            System.out.println("4 - Exibir dados");
            System.out.println("0 - Voltar");

            int op = sc.nextInt();

            try {
                switch (op) {
                    case 1:
                        System.out.print("Valor: ");
                        c.sacar(sc.nextDouble());
                        break;

                    case 2:
                        System.out.print("Valor: ");
                        c.depositar(sc.nextDouble());
                        break;

                    case 3:
                        System.out.print("Conta destino: ");
                        int dest = sc.nextInt();
                        Conta cd = ag.buscarConta(dest);

                        System.out.print("Valor: ");
                        c.transferir(sc.nextDouble(), cd);
                        break;

                    case 4:
                        System.out.println(c);
                        break;

                    case 0:
                        return;
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
}