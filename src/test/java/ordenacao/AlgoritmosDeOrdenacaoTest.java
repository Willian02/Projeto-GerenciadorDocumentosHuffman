package ordenacao;

import core.Documento;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Classe de teste para os AlgoritmosDeOrdenacao.
 * Verifica se cada algoritmo ordena uma lista de documentos corretamente.
 */
public class AlgoritmosDeOrdenacaoTest {

    private AlgoritmosDeOrdenacao ordenador;
    private List<Documento> listaDesordenada;
    private Comparator<Documento> comparadorPorNome;

    @BeforeEach
    public void setUp() {
        ordenador = new AlgoritmosDeOrdenacao();
        comparadorPorNome = Comparator.comparing(Documento::getNome);

        // Cria uma lista desordenada para cada teste
        listaDesordenada = new ArrayList<>();
        listaDesordenada.add(new Documento("C-Doc", ""));
        listaDesordenada.add(new Documento("A-Doc", ""));
        listaDesordenada.add(new Documento("B-Doc", ""));
    }

    private void assertEstaOrdenada(List<Documento> lista) {
        // Método auxiliar para verificar se a lista está em ordem alfabética
        for (int i = 0; i < lista.size() - 1; i++) {
            assertTrue(comparadorPorNome.compare(lista.get(i), lista.get(i + 1)) <= 0,
                    "A lista não está ordenada. Elemento fora de ordem: " + lista.get(i).getNome());
        }
    }

    @Test
    public void deveOrdenarComSelectionSort() {
        ordenador.selectionSort(listaDesordenada, comparadorPorNome);
        assertEstaOrdenada(listaDesordenada);
    }

    @Test
    public void deveOrdenarComMergeSort() {
        ordenador.mergeSort(listaDesordenada, comparadorPorNome);
        assertEstaOrdenada(listaDesordenada);
    }

    @Test
    public void deveOrdenarComQuickSort() {
        ordenador.quickSort(listaDesordenada, comparadorPorNome);
        assertEstaOrdenada(listaDesordenada);
    }

    @Test
    public void deveOrdenarComHeapSort() {
        ordenador.heapSort(listaDesordenada, comparadorPorNome);
        assertEstaOrdenada(listaDesordenada);
    }

    @Test
    public void deveLidarComListaVazia() {
        List<Documento> listaVazia = new ArrayList<>();
        // Tenta ordenar uma lista vazia, não deve dar erro.
        ordenador.quickSort(listaVazia, comparadorPorNome);
        assertTrue(listaVazia.isEmpty(), "A lista vazia deve continuar vazia.");
    }
}
