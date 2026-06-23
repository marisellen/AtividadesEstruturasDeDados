import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Informe o número de discos: ");
        int n = sc.nextInt();

        Pilha origem = new Pilha(n);
        Pilha auxiliar = new Pilha(n);
        Pilha destino = new Pilha(n);

        for (int i = n; i >= 1; i--) {
            origem.empilhar(i);
        }

        imprimirEstado(origem, auxiliar, destino);

        resolverHanoi(n, origem, destino, auxiliar, "Origem", "Destino", "Auxiliar");

        System.out.println("\nTodos os discos foram movidos para a pilha destino!");
        sc.close();
    }

    private static void resolverHanoi(int n, Pilha origem, Pilha destino, Pilha auxiliar, String nomeOrigem, String nomeDestino, String nomeAux) {
        if (n > 0) {
            resolverHanoi(n - 1, origem, auxiliar, destino, nomeOrigem, nomeAux, nomeDestino);

            int disco = origem.desempilhar();
            destino.empilhar(disco);
            System.out.println("Movendo disco " + disco + " de " + nomeOrigem + " para " + nomeDestino);

            imprimirEstado(origem, auxiliar, destino);

            resolverHanoi(n - 1, auxiliar, destino, origem, nomeAux, nomeDestino, nomeOrigem);
        }
    }

    private static void imprimirEstado(Pilha origem, Pilha auxiliar, Pilha destino) {
        origem.imprimir("Origem");
        auxiliar.imprimir("Auxiliar");
        destino.imprimir("Destino");
        System.out.println("------------------------");
    }
}