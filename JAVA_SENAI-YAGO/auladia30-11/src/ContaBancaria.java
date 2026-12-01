import java.util.Scanner;

public class ContaBancaria {

    private double saldo;
    private String titular;
    private String agencia;
    private int numeroConta;
    private String cpf;

    public ContaBancaria(String titular, String cpf,
                         String agencia, int numeroConta,
                         double saldo) {

        this.titular = titular;
        this.cpf = cpf;
        this.agencia = agencia;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
    }

    public void menu() {

        Scanner leia = new Scanner(System.in);

        int opcao;

        do {

            System.out.println("\n===== SISTEMA BANCÁRIO =====");

            System.out.println("1. Ver número da conta");
            System.out.println("2. Ver agência");
            System.out.println("3. Consultar saldo");
            System.out.println("4. Consultar titular da conta");
            System.out.println("5. Sair");

            System.out.print("Digite sua opção: ");
            opcao = leia.nextInt();

            escolha(opcao);

        } while (opcao != 5);
    }

    public void escolha(int opcao) {

        switch (opcao) {

            case 1:
                System.out.println("Número da conta: " + getNumeroConta());
                break;

            case 2:
                System.out.println("Agência: " + getAgencia());
                break;

            case 3:
                System.out.println("Saldo: R$ " + getSaldo());
                break;

            case 4:
                System.out.println("Titular: " + getTitular());
                break;

            case 5:
                System.out.println("Saindo do sistema...");
                break;

            default:
                System.out.println("Opção inválida!");
                break;
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public String getAgencia() {
        return agencia;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public String getCpf() {
        return cpf;
    }
}