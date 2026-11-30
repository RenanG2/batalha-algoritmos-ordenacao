
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Locale;

public class Experimentos {

    // Tamanhos exigidos para os testes do Selection Sort
    private static final int[] TAMANHOS = {
        100, 1000, 5000, 10000, 50000
    };

    private static final int EXECUCOES = 5;
    private static final int WARM_UP = 1;

    public static void executar() throws IOException {

        // Cria a pasta de resultados
        Path pasta = Path.of("resultados");
        Files.createDirectories(pasta);

        // Define onde o CSV será salvo
        Path arquivo = pasta.resolve("resultados_selection_sort.csv");

        try (BufferedWriter writer = Files.newBufferedWriter(arquivo)) {

            // Cabeçalho do CSV
            writer.write(
                "Algoritmo;Tipo;Tamanho;Comparacoes_Media;" +
                "Trocas_Media;Tempo_Medio_ns;Execucoes_Medidas"
            );

            writer.newLine();

            System.out.println("========================================");
            System.out.println(" EXPERIMENTOS - SELECTION SORT");
            System.out.println("========================================");

            // Percorre todos os tamanhos
            for (int tamanho : TAMANHOS) {

                // Executa os três tipos de dados
                testarCenario(
                    "Aleatorio",
                    GeradorDados.gerarAleatorio(tamanho),
                    tamanho,
                    writer
                );

                testarCenario(
                    "Ordenado",
                    GeradorDados.gerarOrdenado(tamanho),
                    tamanho,
                    writer
                );

                testarCenario(
                    "Inversamente Ordenado",
                    GeradorDados.gerarInverso(tamanho),
                    tamanho,
                    writer
                );
            }
        }

        System.out.println("\n========================================");
        System.out.println(" EXPERIMENTOS FINALIZADOS!");
        System.out.println(" Arquivo: " + arquivo.toAbsolutePath());
        System.out.println("========================================");
    }

    private static void testarCenario(
        String tipo,
        int[] vetorOriginal,
        int tamanho,
        BufferedWriter writer
    ) throws IOException {

        long somaComparacoes = 0;
        long somaTrocas = 0;
        double somaTempo = 0;

        // Cria uma cópia para validar o resultado
        int[] referencia = vetorOriginal.clone();
        Arrays.sort(referencia);

        System.out.println(
            "\nTeste: " + tipo + " | Tamanho: " + tamanho
        );

        // Executa cinco vezes
        for (int i = 0; i < EXECUCOES; i++) {

            // Cada execução começa com o mesmo vetor original
            int[] copia = vetorOriginal.clone();

            SelectionSort algoritmo = new SelectionSort();

            algoritmo.sort(copia);

            // Valida o resultado
            if (!algoritmo.isSorted(copia)
                    || !Arrays.equals(copia, referencia)) {

                throw new IllegalStateException(
                    "Erro: o vetor nao foi ordenado corretamente!"
                );
            }

            // Descarta a primeira execução
            if (i < WARM_UP) {

                System.out.println(
                    "Execucao " + (i + 1) + ": Warm-up descartado"
                );

            } else {

                // Acumula os resultados das quatro execuções
                somaComparacoes += algoritmo.getComparisons();
                somaTrocas += algoritmo.getSwaps();
                somaTempo += algoritmo.getExecutionTime();

                System.out.println(
                    "Execucao " + (i + 1) + ": Concluida"
                );
            }
        }

        // Calcula as médias
        double mediaComparacoes =
            (double) somaComparacoes / (EXECUCOES - WARM_UP);

        double mediaTrocas =
            (double) somaTrocas / (EXECUCOES - WARM_UP);

        double mediaTempo =
            somaTempo / (EXECUCOES - WARM_UP);

        // Exibe os resultados
        System.out.println("Comparacoes medias: " + mediaComparacoes);
        System.out.println("Trocas medias: " + mediaTrocas);
        System.out.println(
            "Tempo medio (ns): " +
            String.format(Locale.US, "%.2f", mediaTempo)
        );

        // Grava os resultados no CSV
        writer.write(String.format(
            Locale.US,
            "Selection Sort;%s;%d;%.2f;%.2f;%.2f;4",
            tipo,
            tamanho,
            mediaComparacoes,
            mediaTrocas,
            mediaTempo
        ));

        writer.newLine();

        // Garante que os resultados sejam gravados
        writer.flush();
    }
}
