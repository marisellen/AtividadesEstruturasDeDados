import java.util.*;

public class Main {
    public static void main(String[] args) {
        int N = 1000;
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) arr[i] = i + 1;

        BSTtree arvCrescente = new BSTtree();
        BSTtree arvDecrescente = new BSTtree();
        BSTtree arvBalanceada = new BSTtree();

        //Crescente
        for (int i = 1; i <= N; i++) arvCrescente.insert(i);

        //Decrescente
        for (int i = N; i >= 1; i--) arvDecrescente.insert(i);

        //Personalizada
        List<Integer> seq = new ArrayList<>();
        ((BSTtree<?>) arvBalanceada).gerarSequenciaBalanceada(arr, 0, arr.length -1, seq);
        for (int val : seq) arvBalanceada.insert(val);

        int first = 1;
        int last = N;
        Random rand = new Random();
        int random = rand.nextInt(N) + 1;

        measureTime(arvCrescente, "Árvore Crescente", first, last, random);
        measureTime(arvDecrescente, "Árvore Decrescente", first, last, random);
        measureTime(arvBalanceada, "Árvore Balanceada", first, last, random);
    }
    static void measureTime(BSTtree tree, String name, int target1, int target2, int target3) {
        System.out.println("\n" + name);

        int[] targets = {target1, target2, target3};
        String[] targetNames = {"Primeiro", "Último", "Aleatório"};

        for (int i = 0; i < targets.length; i++) {
            long total = 0;
            for (int j = 0; j < 1000; j++) {
                long start = System.nanoTime();
                tree.search(targets[i]);
                long end = System.nanoTime();
                total += (end - start);
            }
            System.out.println("Tempo médio busca " + targetNames[i] + ": " + (total / 1000) + " ns");
        }
    }
}
/*
*Relatório
*1. Qual teve melhor desempenho na busca?
* A Árvore Balanceada apresentou o melhor desempenho geral.
* Seus tempos médios são os mais baixos e consistentes para buscas no primeiro, último e aleatório,
* indicando eficiência uniforme independentemente da posição do elemento buscado.
*
* 2. Como o balanceamento (ou sua ausência) influenciou nos resultados?
* Árvore Crescente/Decrescente: Quando a árvore está ordenada de forma crescente ou decrescente,
* ela se aproxima de uma lista ligada, tornando algumas buscas mais lentas.
* Árvore Balanceada: Mantém a altura mínima possível, garantindo que todas as operações de busca
* tenham complexidade próxima de O. Isso explica a baixa variação nos tempos de busca e o desempenho
* consistente, independentemente de ser o primeiro, último ou um elemento aleatório.
*
*/