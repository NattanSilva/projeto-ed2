package algoritmosordenacao;

public class SelectionSort implements IAlgoritmoOrdenacao {

    @Override
    public void ordenarVetor(int[] vetor) {

        if (vetor == null || vetor.length <= 1) {
            return;
        }

        for (int i = 0; i < vetor.length; i++) {

            int indiceMenorElemento = i;

            // Encontra o menor elemento do subvetor
            for (int j = i + 1; j < vetor.length; j++) {
                if (vetor[j] < vetor[indiceMenorElemento]) {
                    indiceMenorElemento = j;
                }
            }

            // Troca caso tenha encontrado um elemento menor
            if (indiceMenorElemento != i) {

                int menorElem = vetor[indiceMenorElemento];
                vetor[indiceMenorElemento] = vetor[i];
                vetor[i] = menorElem;

            }
        }
    }

    @Override
    public String toString() {
        return "SelectionSort";
    }
}
