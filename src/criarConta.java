import java.util.*;

public class criarConta {
    private int saldo;

    public criarConta(int saldo) {
        this.saldo = saldo;
    }

    // depósito com taxa de 5
    public void deposito(int valor) {
        saldo += valor;
        saldo -= 5; // taxa
        System.out.println("Depósito de R$" + valor + " realizado (taxa de R$5).");
    }

    // saque com taxa de 5
    public void Sacar(int valor) {
        int total = valor + 5; // saque + taxa
        if (saldo >= total) {
            saldo -= total;
            System.out.println("Saque de R$" + valor + " realizado (taxa de R$5).");
        } else {
            System.out.println("Saldo insuficiente!");
        }
    }

    public int getSaldo() {
        return saldo;
    }

    public static void main(String[] args) {
        criarConta minhaConta = new criarConta(0);

        Scanner ler = new Scanner(System.in);

        while (true) {
            System.out.println("\nEscolha um numero: ");
            System.out.println("0 - Sair");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Mostrar saldo");
            System.out.println("3 - Saque");
            System.out.println("4 - Deposito");

            int opcaoMenu = ler.nextInt();

            if (opcaoMenu == 0) {
                System.out.println("Saindo do sistema...");
                break;
            }

            switch (opcaoMenu) {
                case 1:
                    System.out.print("Digite o numero da conta: ");
                    int numeroConta = ler.nextInt();
                    ler.nextLine(); // consumir quebra de linha
                    System.out.print("Digite seu nome: ");
                    String nome = ler.nextLine();
                    System.out.println("Conta criada: Conta " + numeroConta + " Nome: " + nome);
                    break;

                case 2:
                    System.out.println("Seu saldo é: R$" + minhaConta.getSaldo());
                    break;

                case 3:
                    System.out.print("Digite o valor do saque: ");
                    int valorSaque = ler.nextInt();
                    minhaConta.Sacar(valorSaque);
                    System.out.println("Saldo atual: R$" + minhaConta.getSaldo());
                    break;

                case 4:
                    System.out.print("Digite o valor do depósito: ");
                    int valorDeposito = ler.nextInt();
                    minhaConta.deposito(valorDeposito);
                    System.out.println("Saldo atual: R$" + minhaConta.getSaldo());
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }

        ler.close();
    }
}
