package ordenacao;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Implementa vários algoritmos de ordenação de forma genérica.
 * Pode ordenar qualquer tipo de lista (ex: Documento, Postagem),
 * desde que um Comparator seja fornecido.
 */
public class AlgoritmosDeOrdenacao {

    // A assinatura de cada método agora usa <T> para indicar que é genérico.
    // Todas as referências a 'Documento' foram trocadas por 'T'.

    // ====================================================================
    // 1. SELECTION SORT - O(n^2)
    // ====================================================================
    public <T> void selectionSort(List<T> lista, Comparator<T> comparador) {
        if (lista == null || lista.size() <= 1) return;
        int n = lista.size();
        for (int i = 0; i < n - 1; i++) {
            int indiceDoMenor = i;
            for (int j = i + 1; j < n; j++) {
                if (comparador.compare(lista.get(j), lista.get(indiceDoMenor)) < 0) {
                    indiceDoMenor = j;
                }
            }
            trocar(lista, i, indiceDoMenor);
        }
    }

    // ====================================================================
    // 2. MERGE SORT - O(n log n)
    // ====================================================================
    public <T> void mergeSort(List<T> lista, Comparator<T> comparador) {
        if (lista == null || lista.size() <= 1) return;
        mergeSortRecursivo(lista, 0, lista.size() - 1, comparador);
    }

    private <T> void mergeSortRecursivo(List<T> lista, int inicio, int fim, Comparator<T> comparador) {
        if (inicio < fim) {
            int meio = inicio + (fim - inicio) / 2;
            mergeSortRecursivo(lista, inicio, meio, comparador);
            mergeSortRecursivo(lista, meio + 1, fim, comparador);
            intercalar(lista, inicio, meio, fim, comparador);
        }
    }

    private <T> void intercalar(List<T> lista, int inicio, int meio, int fim, Comparator<T> comparador) {
        List<T> auxiliar = new ArrayList<>();
        int i = inicio, j = meio + 1;
        while (i <= meio && j <= fim) {
            if (comparador.compare(lista.get(i), lista.get(j)) <= 0) {
                auxiliar.add(lista.get(i++));
            } else {
                auxiliar.add(lista.get(j++));
            }
        }
        while (i <= meio) auxiliar.add(lista.get(i++));
        while (j <= fim) auxiliar.add(lista.get(j++));
        for (int k = 0; k < auxiliar.size(); k++) {
            lista.set(inicio + k, auxiliar.get(k));
        }
    }

    // ====================================================================
    // 3. QUICK SORT - O(n log n) em média, O(n^2) no pior caso
    // ====================================================================
    public <T> void quickSort(List<T> lista, Comparator<T> comparador) {
        if (lista == null || lista.size() <= 1) return;
        quickSortRecursivo(lista, 0, lista.size() - 1, comparador);
    }
    
    private <T> void quickSortRecursivo(List<T> lista, int inicio, int fim, Comparator<T> comparador) {
        if (inicio < fim) {
            int pivo = particionar(lista, inicio, fim, comparador);
            quickSortRecursivo(lista, inicio, pivo - 1, comparador);
            quickSortRecursivo(lista, pivo + 1, fim, comparador);
        }
    }

    private <T> int particionar(List<T> lista, int inicio, int fim, Comparator<T> comparador) {
        T pivo = lista.get(fim);
        int i = (inicio - 1);
        for (int j = inicio; j < fim; j++) {
            if (comparador.compare(lista.get(j), pivo) <= 0) {
                i++;
                trocar(lista, i, j);
            }
        }
        trocar(lista, i + 1, fim);
        return i + 1;
    }

    // ====================================================================
    // 4. HEAP SORT - O(n log n)
    // ====================================================================
    public <T> void heapSort(List<T> lista, Comparator<T> comparador) {
        if (lista == null || lista.size() <= 1) return;
        int n = lista.size();
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(lista, n, i, comparador);
        }
        for (int i = n - 1; i > 0; i--) {
            trocar(lista, 0, i);
            heapify(lista, i, 0, comparador);
        }
    }

    private <T> void heapify(List<T> lista, int n, int i, Comparator<T> comparador) {
        int maior = i;
        int esquerda = 2 * i + 1;
        int direita = 2 * i + 2;
        if (esquerda < n && comparador.compare(lista.get(esquerda), lista.get(maior)) > 0) maior = esquerda;
        if (direita < n && comparador.compare(lista.get(direita), lista.get(maior)) > 0) maior = direita;
        if (maior != i) {
            trocar(lista, i, maior);
            heapify(lista, n, maior, comparador);
        }
    }

    // ====================================================================
    // MÉTODO AUXILIAR
    // ====================================================================
    private <T> void trocar(List<T> lista, int i, int j) {
        T temp = lista.get(i);
        lista.set(i, lista.get(j));
        lista.set(j, temp);
    }
}
