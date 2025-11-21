package ed2.projeto.algoritmosordenacao;

/**
 * Implementação do algoritmo BubbleSort.
 * 
 * Autor original: Hilario Tomaz Alves de Oliveira
 * Ajustado e completado para o projeto.
 */

public class BubbleSort implements IAlgoritmoOrdenacao {

    @Override
    public void ordenarVetor(int[] vetor) {

        // Verificação básica: vetor nulo ou vazio não precisa ordenar
        if (vetor == null || vetor.length <= 1) {
            return;
        }

        boolean isTroca;
        int tamanhoVetorMenosUm = vetor.length - 1;

        // Laço externo executa enquanto houver trocas
        do {

            isTroca = false;

            // Percorre o vetor realizando comparações e trocas
            for (int i = 0; i < tamanhoVetorMenosUm; i++) {

                // Troca se o elemento atual for maior que o próximo
                if (vetor[i] > vetor[i + 1]) {

                    int aux = vetor[i];
                    vetor[i] = vetor[i + 1];
                    vetor[i + 1] = aux;

                    isTroca = true; // indica que houve troca
                }

            } // fim do for

        } while (isTroca); // repete enquanto houver trocas
    }

    @Override
    public String toString() {
        return "BubbleSort";
    }

}
