import java.util.Scanner;

public class LoginBanco {

    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);

        ContaBancaria[] contas = new ContaBancaria[100];

        int quantidadeContas = 0;
        int opcao;

        String agenciaPadrao = "1234";

        do {

            System.out.println("\n===== BANCO =====");
            System.out.println("Olá, seja bem-vindo ao sistema bancário!");

            System.out.println("\n1. Fazer login");
            System.out.println("2. Criar uma conta");
            System.out.println("3. Sair");

            System.out.print("Escolha uma opção: ");
            opcao = leia.nextInt();

            switch (opcao) {

                case 1:

                    System.out.println("\n===== LOGIN =====");

                    System.out.print("Digite o número da conta: ");
                    int numeroDigitado = leia.nextInt();

                    System.out.print("Digite a agência: ");
                    String agenciaDigitada = leia.next();

                    boolean encontrado = false;

                    for (int i = 0; i < quantidadeContas; i++) {

                        if (contas[i].getNumeroConta() == numeroDigitado
                                && contas[i].getAgencia().equals(agenciaDigitada)) {

                            System.out.println("Login realizado com sucesso!");

                            contas[i].menu();

                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Conta não encontrada!");
                    }

                    break;

                case 2:

                    leia.nextLine();

                    if (quantidadeContas >= contas.length) {
                        System.out.println("Limite de contas atingido!");
                        break;
                    }

                    System.out.println("\n===== CRIAR CONTA =====");

                    System.out.print("Digite o nome do titular: ");
                    String titular = leia.nextLine();

                    System.out.print("Digite o CPF: ");
                    String cpf = leia.nextLine();

                    int novoNumero = NumeroDaConta.gerarNumeroConta();

                    ContaBancaria novaConta = new ContaBancaria(
                            titular,
                            cpf,
                            agenciaPadrao,
                            novoNumero,
                            0.0);

                    contas[quantidadeContas] = novaConta;

                    quantidadeContas++;

                    System.out.println("\nConta criada com sucesso!");

                    System.out.println("Titular: " + novaConta.getTitular());
                    System.out.println("CPF: " + novaConta.getCpf());
                    System.out.println("Agência: " + novaConta.getAgencia());
                    System.out.println("Número da conta: " + novaConta.getNumeroConta());

                    break;

                case 3:

                    System.out.println("Saindo do sistema...");
                    break;

                default:

                    System.out.println("Opção inválida!");
                    break;
            }

        } while (opcao != 3);

        leia.close();
    }
}