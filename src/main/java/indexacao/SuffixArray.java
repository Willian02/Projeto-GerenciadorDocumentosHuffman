package indexacao;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementa uma estrutura de Suffix Array e LCP Array para um determinado texto.
 */
public class SuffixArray {

    private static class Suffix implements Comparable<Suffix> {
        final int index;
        final String text;

        Suffix(String text, int index) {
            this.text = text;
            this.index = index;
        }

        @Override
        public int compareTo(Suffix other) {
            return this.text.compareTo(other.text);
        }
    }

    private final String originalText;
    private final Suffix[] suffixes;
    private final int[] lcp; // O nosso novo LCP Array

    /**
     * Construtor que recebe um texto e constrói o Suffix Array e o LCP Array.
     */
    public SuffixArray(String text) {
        this.originalText = text;
        int n = text.length();
        this.suffixes = new Suffix[n];

        for (int i = 0; i < n; i++) {
            suffixes[i] = new Suffix(text.substring(i), i);
        }
        Arrays.sort(suffixes);
        
        // Depois de ordenar, construímos o LCP Array
        this.lcp = buildLCPArray();
    }

    /**
     * Constrói o LCP Array usando o Algoritmo de Kasai em tempo linear O(n).
     */
    private int[] buildLCPArray() {
        int n = suffixes.length;
        int[] lcpArray = new int[n];
        int[] rank = new int[n];

        // O array 'rank' mapeia o índice original para a sua posição no Suffix Array ordenado
        for (int i = 0; i < n; i++) {
            rank[suffixes[i].index] = i;
        }

        int k = 0; // Comprimento do LCP atual
        for (int i = 0; i < n; i++) {
            if (rank[i] == n - 1) {
                k = 0;
                continue;
            }
            int j = suffixes[rank[i] + 1].index;
            while (i + k < n && j + k < n && originalText.charAt(i + k) == originalText.charAt(j + k)) {
                k++;
            }
            lcpArray[rank[i]] = k;
            if (k > 0) {
                k--;
            }
        }
        return lcpArray;
    }

    /**
     * Usa o LCP Array para encontrar a substring que mais se repete no texto.
     * @return A substring mais longa que aparece pelo menos duas vezes.
     */
    public String maiorSubstringRepetida() {
        int maxLen = 0;
        int maxIndex = -1;

        for (int i = 0; i < lcp.length; i++) {
            if (lcp[i] > maxLen) {
                maxLen = lcp[i];
                maxIndex = i;
            }
        }

        if (maxIndex != -1) {
            return suffixes[maxIndex].text.substring(0, maxLen);
        }

        return "Nenhuma substring repetida encontrada.";
    }

    /**
     * Busca por todas as ocorrências de um padrão no texto.
     */
    public List<Integer> search(String pattern) {
        // (Este método continua exatamente o mesmo)
        List<Integer> result = new ArrayList<>();
        int n = suffixes.length;
        int l = 0, r = n - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (suffixes[mid].text.startsWith(pattern)) {
                int first = mid;
                while (first > l && suffixes[first - 1].text.startsWith(pattern)) first--;
                int last = mid;
                while (last < r && suffixes[last + 1].text.startsWith(pattern)) last++;
                for (int i = first; i <= last; i++) {
                    result.add(suffixes[i].index);
                }
                return result;
            }
            int cmp = suffixes[mid].text.compareTo(pattern);
            if (cmp < 0) l = mid + 1;
            else r = mid - 1;
        }
        return result;
    }
}
