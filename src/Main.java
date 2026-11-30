
public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("     BATALHA DOS ALGORITMOS");
        System.out.println("          SELECTION SORT");
        System.out.println("========================================");

        try {

            // Inicia os experimentos
            Experimentos.executar();

            System.out.println("\n========================================");
            System.out.println("     PROJETO EXECUTADO COM SUCESSO!");
            System.out.println("========================================");

        } catch (Exception e) {

            System.out.println("\nERRO DURANTE A EXECUCAO DO PROJETO:");

            System.out.println(e.getMessage());

            e.printStackTrace();
        }
    }
}
