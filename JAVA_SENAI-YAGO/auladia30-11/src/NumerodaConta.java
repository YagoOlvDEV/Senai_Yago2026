public class NumeroDaConta {

    private static int numeroConta = 0;

    public static int gerarNumeroConta() {

        numeroConta++;

        return numeroConta;
    }
}