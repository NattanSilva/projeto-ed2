package algoritmosordenacao;

import java.util.Random;

/**
 * 
 * @author Hilario
 *
 */

public class Utils {

  private Utils() {
  }

  // Métodos

  public static void imprimirVetor(int[] vetor) {

    if (vetor == null) {
      System.out.print("  Vetor = {null}");
      return;
    }

    System.out.print("  Vetor = {");

    for (int i = 0; i < vetor.length; i++) {

      System.out.print(vetor[i]);

      if (i < (vetor.length - 1)) {

        System.out.print(", ");

      }

    }

    System.out.print("}");
  }

  public static int[] gerarVetor(int tamanhoVetor, int limiteSuperior) {

    Random random = new Random();

    int[] vetor = new int[tamanhoVetor];

    for (int i = 0; i < tamanhoVetor; i++) {

      int numero = random.nextInt(limiteSuperior);

      vetor[i] = numero;

    } // FOR VETOR

    return vetor;

  }

  // Extra (útil no projeto): copiar vetor
  public static int[] copiarVetor(int[] vetor) {

    if (vetor == null) return null;

    int[] novo = new int[vetor.length];

    for (int i = 0; i < vetor.length; i++) {
      novo[i] = vetor[i];
    }

    return novo;
  }

  // Extra (ajuda no Main)
  public static void imprimirLinha() {
    System.out.println("-----------------------------------------------");
  }

}
