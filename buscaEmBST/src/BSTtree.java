import java.util.*;
import java.util.stream.IntStream;

public class BSTtree<T extends Comparable<T>> {
    protected Node root;
    protected static int N = 10000;
    protected static List<Integer> list = new ArrayList<>(IntStream.rangeClosed(1, N).boxed().toList());

    public BSTtree() {
        root = null;
    }

    public BSTtree(Node key) {
        this.root = new Node(key);
    }

    public static void gerarSequenciaBalanceada(int[] arr, int inicio, int fim, List<Integer> list) {
        if (inicio > fim) return;
        int meio = (inicio + fim) / 2;
        list.add(arr[meio]);
        gerarSequenciaBalanceada(arr, inicio, meio -1, list);
        gerarSequenciaBalanceada(arr, meio +1, fim, list);
    }

    public void insert(T data){
        root = insertRec(root, data);

    }

    public Node<T> insertRec(Node<T> actual, T data){
        if (actual == null) return new Node<T>(data);
        if (data.compareTo((T) actual.getData()) < 0){
            actual.setLeft(insertRec(actual.getLeft(), data));
        }else if (data.compareTo((T) actual.getData()) > 0){
            actual.setRight(insertRec(actual.getRight(), data));
        }
        return null;
    }

    boolean search(T data) {
        return searchRec(root, data);
    }

    private boolean searchRec(Node<T> actual, T data) {
        if (actual == null) return false;
        if (data == actual.getData()) return true;
        return data.compareTo(actual.getData()) < 0
                ? searchRec(actual.getLeft(), data)
                : searchRec(actual.getRight(), data);
    }

    }
