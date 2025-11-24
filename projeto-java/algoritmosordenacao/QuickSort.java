package algoritmosordenacao;

public class QuickSort implements IAlgoritmoOrdenacao {

  public QuickSort() { }

  @Override
  public void ordenarVetor(int[] vetor) {

    if (vetor == null || vetor.length <= 1) {
      return;
    }

    this.quickSort(vetor, 0, vetor.length - 1);
  }

  public void quickSort(int[] vetor, int p, int r) {

    if (p < r) {
      int q = this.particao(vetor, p, r);

      // Parte esquerda
      this.quickSort(vetor, p, q);

      // Parte direita
      this.quickSort(vetor, q + 1, r);
    }
  }

  private int particao(int vetor[], int p, int r) {

    int pivo = vetor[(p + r) / 2];

    int i = p - 1;
    int j = r + 1;

    while (i < j) {

      // Move j para esquerda enquanto vetor[j] > pivo
      do {
        j--;
      } while (vetor[j] > pivo);

      // Move i para direita enquanto vetor[i] < pivo
      do {
        i++;
      } while (vetor[i] < pivo);

      // Troca enquanto índices não se cruzam
      if (i < j) {
        this.troca(vetor, i, j);
      }
    }

    return j;  
  }

  private void troca(int vetor[], int i, int j) {

    int aux = vetor[i];
    vetor[i] = vetor[j];
    vetor[j] = aux;
  }

  @Override
  public String toString() {
    return "QuickSort";
  }

}
