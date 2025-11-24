package algoritmosordenacao;


public class InsertionSort implements IAlgoritmoOrdenacao {

  @Override
  public void ordenarVetor(int[] vetor) {

    // proteção contra vetor nulo ou vazio
    if (vetor == null || vetor.length <= 1) {
      return;
    }

    for (int i = 1; i < vetor.length; i++) {

      int aux = vetor[i];
      int indiceJ = i - 1;

      // desloca valores maiores para a direita
      while (indiceJ >= 0 && aux < vetor[indiceJ]) {

        vetor[indiceJ + 1] = vetor[indiceJ];

        indiceJ = indiceJ - 1;
      }

      // coloca o elemento no local correto
      vetor[indiceJ + 1] = aux;

    } // FOR ELEMENTOS

  }

  @Override
  public String toString() {

    return "InsertionSort";

  }

}
