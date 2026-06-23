public class Pilha {
    private int[] elementos;
    private int topo;

    public Pilha(int capacidade) {
        elementos = new int[capacidade];
        topo = -1;
    }

    public boolean vazia() {
        return topo == -1;
    }

    public int tamanho() {
        return topo + 1;
    }

    public int topo() {
        if (vazia()) {
            throw new RuntimeException("Pilha vazia");
        }
        return elementos[topo];
    }

    public void empilhar(int valor) {
        if (!vazia() && valor > topo()) {
            throw new RuntimeException("Movimento inválido: não pode colocar disco maior sobre menor");
        }
        elementos[++topo] = valor;
    }

    public int desempilhar() {
        if (vazia()) {
            throw new RuntimeException("Pilha vazia");
        }
        return elementos[topo--];
    }

    public void imprimir(String nome) {
        System.out.print(nome + ": ");
        for (int i = 0; i <= topo; i++) {
            System.out.print(elementos[i] + " ");
        }
        System.out.println();
    }
}
