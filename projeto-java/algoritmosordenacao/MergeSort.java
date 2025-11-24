package algoritmosordenacao;

public class MergeSort implements IAlgoritmoOrdenacao {

  @Override
  public void ordenarVetor(int[] vetor) {
    if (vetor == null || vetor.length <= 1) {
      return;
    }

    this.mergeSort(vetor, 0, vetor.length - 1);
  }

  public void mergeSort(int[] vetor, int inicio, int fim) {
    if (inicio < fim) {

      int meio = (inicio + fim) / 2;

      // Divide recursivamente as duas metades
      mergeSort(vetor, inicio, meio);
      mergeSort(vetor, meio + 1, fim);

      // Combina as duas partes ordenadas
      intercala(vetor, inicio, fim, meio);
    }
  }

  private void intercala(int[] vetor, int inicio, int fim, int meio) {

    int[] aux = new int[vetor.length];

    int inicioVetor1 = inicio;
    int inicioVetor2 = meio + 1;

    int posLivre = inicio;

    // Intercala enquanto houver elementos nas duas metades
    while (inicioVetor1 <= meio && inicioVetor2 <= fim) {

      if (vetor[inicioVetor1] <= vetor[inicioVetor2]) {
        aux[posLivre] = vetor[inicioVetor1];
        inicioVetor1++;
      } else {
        aux[posLivre] = vetor[inicioVetor2];
        inicioVetor2++;
      }

      posLivre++;
    }

    // Copia o restante da primeira metade
    for (int i = inicioVetor1; i <= meio; i++) {
      aux[posLivre] = vetor[i];
      posLivre++;
    }

    // Copia o restante da segunda metade
    for (int i = inicioVetor2; i <= fim; i++) {
      aux[posLivre] = vetor[i];
      posLivre++;
    }

    // Copia tudo de volta para o vetor original
    for (int i = inicio; i <= fim; i++) {
      vetor[i] = aux[i];
    }
  }

  @Override
  public String toString() {
    return "MergeSort";
  }
}
