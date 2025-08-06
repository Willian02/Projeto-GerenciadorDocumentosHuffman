package core;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

/**
 * Classe de teste para a ListaEncadeada genérica.
 * Testa as operações básicas de inserção, remoção e conversão.
 */
public class ListaEncadeadaTest {

    private ListaEncadeada<Documento> lista;
    private Documento doc1;
    private Documento doc2;

    @BeforeEach
    public void setUp() {
        lista = new ListaEncadeada<>();
        doc1 = new Documento("doc1", "conteudo 1");
        doc2 = new Documento("doc2", "conteudo 2");
    }

    @Test
    public void deveInserirUmElementoCorretamente() {
        lista.inserir(doc1);
        List<Documento> resultado = lista.paraLista();

        assertEquals(1, resultado.size(), "A lista deveria ter 1 elemento.");
        assertEquals(doc1, resultado.get(0), "O elemento na lista deveria ser o doc1.");
    }

    @Test
    public void deveInserirMultiplosElementos() {
        lista.inserir(doc1);
        lista.inserir(doc2);
        List<Documento> resultado = lista.paraLista();

        assertEquals(2, resultado.size(), "A lista deveria ter 2 elementos.");
        assertTrue(resultado.contains(doc1) && resultado.contains(doc2), "A lista deveria conter ambos os documentos.");
    }

    @Test
    public void deveRemoverElementoExistente() {
        lista.inserir(doc1);
        lista.inserir(doc2);

        lista.remover(doc1); // Remove o primeiro documento
        List<Documento> resultado = lista.paraLista();

        assertEquals(1, resultado.size(), "A lista deveria ter apenas 1 elemento após a remoção.");
        assertFalse(resultado.contains(doc1), "A lista não deveria mais conter o doc1.");
        assertTrue(resultado.contains(doc2), "A lista ainda deveria conter o doc2.");
    }

    @Test
    public void naoDeveAlterarListaAoRemoverElementoInexistente() {
        lista.inserir(doc1);
        lista.inserir(doc2);
        Documento doc3 = new Documento("doc3", "conteudo 3");

        lista.remover(doc3); // Tenta remover um documento que não está na lista
        List<Documento> resultado = lista.paraLista();

        assertEquals(2, resultado.size(), "O tamanho da lista não deveria mudar ao tentar remover um elemento inexistente.");
    }

    @Test
    public void deveConverterParaListaJavaCorretamente() {
        lista.inserir(doc1);
        lista.inserir(doc2);
        
        List<Documento> listaConvertida = lista.paraLista();

        assertNotNull(listaConvertida);
        assertEquals(2, listaConvertida.size());
        assertEquals(doc1.getNome(), listaConvertida.get(0).getNome());
    }
}
