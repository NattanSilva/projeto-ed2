import algoritmosordenacao.BubbleSort;
import algoritmosordenacao.InsertionSort;
import algoritmosordenacao.MergeSort;
import algoritmosordenacao.QuickSort;
import algoritmosordenacao.SelectionSort;
import algoritmosordenacao.Utils;
import algoritmosordenacao.IAlgoritmoOrdenacao;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== MENU - ALGORITMOS DE ORDENACAO =====");
            System.out.println("1 - BubbleSort");
            System.out.println("2 - InsertionSort");
            System.out.println("3 - SelectionSort");
            System.out.println("4 - MergeSort");
            System.out.println("5 - QuickSort");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            if (opcao == 0) {
                System.out.println("Encerrando...");
                break;
            }

            // Vetor fixo de exemplo (pode trocar se quiser)
            int[] vetor = { 10, 7, 3, 1, 9, 4, 6 };

            System.out.print("\nVetor original:");
            Utils.imprimirVetor(vetor);
            System.out.println();

            IAlgoritmoOrdenacao algoritmo = null;

            switch (opcao) {
                case 1:
                    algoritmo = new BubbleSort();
                    break;
                case 2:
                    algoritmo = new InsertionSort();
                    break;
                case 3:
                    algoritmo = new SelectionSort();
                    break;
                case 4:
                    algoritmo = new MergeSort();
                    break;
                case 5:
                    algoritmo = new QuickSort();
                    break;
                default:
                    System.out.println("Opção inválida!");
                    continue;
            }

            System.out.println("\nExecutando: " + algoritmo);

            algoritmo.ordenarVetor(vetor);

            System.out.print("Vetor ordenado:");
            Utils.imprimirVetor(vetor);
            System.out.println("\n");

        } while (opcao != 0);

        scanner.close();
    }
}
