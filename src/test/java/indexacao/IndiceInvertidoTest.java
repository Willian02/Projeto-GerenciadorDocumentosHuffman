package indexacao;

import core.Documento;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

/**
 * Classe de teste para o IndiceInvertido.
 * Garante que a indexação de palavras e a busca, agora com frequência,
 * estão a funcionar corretamente.
 */
public class IndiceInvertidoTest {

    private IndiceInvertido indice;

    @BeforeEach
    public void setUp() {
        indice = new IndiceInvertido();
    }

    @Test
    public void deveRetornarListaVaziaSePalavraNaoExiste() {
        List<Postagem> resultados = indice.buscar("palavra_inexistente");
        assertTrue(resultados.isEmpty(), "A busca por palavra inexistente deveria retornar uma lista vazia.");
    }

    @Test
    public void deveIndexarUmDocumentoCorretamente() {
        Documento doc1 = new Documento("doc1", "o rato roeu a roupa");
        indice.adicionarDocumento(doc1);

        List<Postagem> resultados = indice.buscar("rato");
        assertEquals(1, resultados.size(), "Deveria encontrar 1 postagem para a palavra 'rato'.");
        
        Postagem postagem = resultados.get(0);
        assertEquals(doc1.getId(), postagem.getDocId(), "O ID do documento na postagem está incorreto.");
        assertEquals(1, postagem.getFrequencia(), "A frequência da palavra deveria ser 1.");
    }

    @Test
    public void deveIndexarMultiplosDocumentos() {
        Documento doc1 = new Documento("doc1", "gatos sao fofos");
        Documento doc2 = new Documento("doc2", "caes sao leais");
        Documento doc3 = new Documento("doc3", "gatos e caes");

        indice.adicionarDocumento(doc1);
        indice.adicionarDocumento(doc2);
        indice.adicionarDocumento(doc3);

        List<Postagem> resultadosGatos = indice.buscar("gatos");
        assertEquals(2, resultadosGatos.size());
        assertTrue(resultadosGatos.stream().anyMatch(p -> p.getDocId() == doc1.getId()));
        assertTrue(resultadosGatos.stream().anyMatch(p -> p.getDocId() == doc3.getId()));
    }
    
    @Test
    public void deveContarFrequenciaCorretamente() {
        Documento doc1 = new Documento("doc1", "teste teste teste");
        indice.adicionarDocumento(doc1);

        List<Postagem> resultados = indice.buscar("teste");
        assertEquals(1, resultados.size(), "Deveria haver apenas uma postagem para o documento.");
        
        Postagem postagem = resultados.get(0);
        assertEquals(3, postagem.getFrequencia(), "A frequência da palavra 'teste' deveria ser 3.");
    }

    @Test
    public void deveIgnorarPontuacaoECase() {
        Documento doc1 = new Documento("doc1", "Java, é uma linguagem. JAVA é poderosa!");
        indice.adicionarDocumento(doc1);
        
        List<Postagem> resultados = indice.buscar("java");
        assertEquals(1, resultados.size());
        
        Postagem postagem = resultados.get(0);
        assertEquals(2, postagem.getFrequencia(), "A frequência da palavra 'java' deveria ser 2.");
    }
}
