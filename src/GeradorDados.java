
import java.util.Random;

public class GeradorDados {

    // Gera um vetor com números aleatórios
    public static int[] gerarAleatorio(int tamanho) {

        int[] array = new int[tamanho];
        Random random = new Random();

        for (int i = 0; i < tamanho; i++) {
            array[i] = random.nextInt(tamanho * 10 + 1);
        }

        return array;
    }

    // Gera um vetor em ordem crescente
    public static int[] gerarOrdenado(int tamanho) {

        int[] array = new int[tamanho];

        for (int i = 0; i < tamanho; i++) {
            array[i] = i + 1;
        }

        return array;
    }

    // Gera um vetor em ordem decrescente
    public static int[] gerarInverso(int tamanho) {

        int[] array = new int[tamanho];

        for (int i = 0; i < tamanho; i++) {
            array[i] = tamanho - i;
        }

        return array;
    }
}
