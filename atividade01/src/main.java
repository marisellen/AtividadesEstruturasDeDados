import java.util.Random;

public class main {
    public static void main(String[] args) {

        int N = 1_000_000;
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) arr[i] = i;

        Random rand = new Random();

        int[] keys = {arr[0], arr[N - 1], arr[rand.nextInt(N)]};
        String[] names = {"start", "middle", "random" };

        int key = 0;
        for (int t = 0; t < keys.length; t++) {
            key = keys[t];
            System.out.println("\n>>> Cenário: " + names[t] + " (alvo=" + key + ")");
        }

        long start = System.nanoTime();
        for (int i = 0; i < 1000; i++) compareSearches.linearSearch(arr, key);
        long end = System.nanoTime();
        long timeLin = end - start;

        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) compareSearches.BinarySearch(arr, key);
        end = System.nanoTime();
        long timeBin = end - start;

        double msLin = timeLin / 1_000_000;
        double msBin = timeBin / 1_000_000;
        System.out.printf("Linear = %.2f ms | Binária = %.2f ms%n", msLin, msBin);

    }

    /*
    * Relatório
    * 1) Busca Sequencial é mais lenta quando o alvo está no final do vetor (pior caso).
    *    Busca Sequencial é mais rápida quando o alvo está no início (melhor caso).
    *    Busca Binária é rápida independente da posição.
    *
    * 2) Sequencial: o tempo cresce com a posição do alvo (quanto mais no final, mais lento).
    *    Binária: não há impacto significativo da posição.
    *
    * 3) Aumentando para 10 milhões: Sequencial piora e Binária cresce muito pouco.
    *    Diminuindo N: Diferença entre os métodos fica pouco perceptível.
    * */
}
