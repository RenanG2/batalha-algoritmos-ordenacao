
public class SelectionSort implements SortingAlgorithm {

    private long comparisons;
    private long swaps;
    private long executionTime;

    @Override
    public void sort(int[] array) {

        // Reinicia os contadores
        comparisons = 0;
        swaps = 0;

        // Marca o início da execução
        long startTime = System.nanoTime();

        // Percorre o vetor
        for (int i = 0; i < array.length - 1; i++) {

            // Considera que a posição atual tem o menor valor
            int minIndex = i;

            // Procura o menor elemento nas posições seguintes
            for (int j = i + 1; j < array.length; j++) {

                comparisons++;

                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }

            // Realiza a troca se encontrou um valor menor
            if (minIndex != i) {

                int temp = array[i];
                array[i] = array[minIndex];
                array[minIndex] = temp;

                swaps++;
            }
        }

        // Marca o fim da execução
        long endTime = System.nanoTime();

        // Calcula o tempo total
        executionTime = endTime - startTime;
    }

    @Override
    public long getComparisons() {
        return comparisons;
    }

    @Override
    public long getSwaps() {
        return swaps;
    }

    @Override
    public long getExecutionTime() {
        return executionTime;
    }

    @Override
    public boolean isSorted(int[] array) {

        for (int i = 0; i < array.length - 1; i++) {

            if (array[i] > array[i + 1]) {
                return false;
            }
        }

        return true;
    }
}
