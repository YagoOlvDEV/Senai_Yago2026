public class Notas {
    public static void main(String[] args) throws Exception {
        ordenarnotas();
        ordenarnotas2();
        semOrdenação();
        
    }




    public static double ordenarnotas() {
        double aux;
        double[] notas = {7.5, 9.0, 4.5, 8.0, 6.0};
        System.out.println("Notas ordenadas de forma crescente: ");
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas.length - 1; j++) {
                if (notas[j] > notas[j + 1]) {
                    aux = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = aux;
                }
            }
        }
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota " + i + ": " + notas[i] + " ");

        }
        System.out.println();
        return notas[notas.length - 1];
    }
    public static double ordenarnotas2() {
        double aux;
        double[] notas = {7.5, 9.0, 4.5, 8.0, 6.0};
        System.out.println("Notas ordenadas de forma decrescente: ");
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas.length - 1; j++) {
                if (notas[j] < notas[j + 1]) {
                    aux = notas[j]; 
                    notas[j] = notas[j + 1];
                    notas[j + 1] = aux;
                }
            }
        }
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota "+i+": "+notas[i] + " ");
        }
        System.out.println();
        return notas[notas.length - 1];
        
    }
    public static double semOrdenação() {
        double[] notas = {7.5, 9.0, 4.5, 8.0, 6.0};
        System.out.println("Notas sem ordenação: " ); 
          for (int j = 0; j < notas.length; j++)
            System.out.print("Nota "+j+": "+notas[j] + " ");
        System.out.println();
        return 0;
    }
}
