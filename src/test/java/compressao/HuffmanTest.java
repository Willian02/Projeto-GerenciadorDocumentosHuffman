package compressao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de teste para a classe Huffman.
 * Garante que a lógica de compressão está a funcionar como esperado.
 */
public class HuffmanTest {

    private Huffman huffman;

    @BeforeEach
    public void setUp() {
        huffman = new Huffman();
    }

    @Test
    public void deveComprimirTextoSimplesCorretamente() {
        // Testa um caso simples e previsível.
        // Frequências: a=3, b=2, c=1.
        // Códigos esperados (podem variar, mas o comprimento deve ser consistente):
        // a -> 1, b -> 01, c -> 00
        String texto = "aaabbc";
        String comprimido = huffman.comprimir(texto);

        // A asserção principal é que o texto comprimido seja menor que o original.
        // Tamanho original = 6 chars * 8 bits/char = 48 bits.
        assertTrue(comprimido.length() < 48, "O texto comprimido deveria ser menor que o original.");
        
        // Exemplo de verificação do comprimento exato (depende dos códigos gerados):
        // 3 * (código de a) + 2 * (código de b) + 1 * (código de c)
        // 3 * 1 + 2 * 2 + 1 * 2 = 3 + 4 + 2 = 9
        assertEquals(9, comprimido.length());
    }

    @Test
    public void deveLidarComTextoDeCaractereUnico() {
        // Se o texto tem apenas um tipo de caractere, o código de Huffman deve ser "0".
        String texto = "aaaaa";
        String comprimido = huffman.comprimir(texto);

        // O resultado deve ser uma string de "0"s com o mesmo comprimento do texto original.
        assertEquals("00000", comprimido);
    }

    @Test
    public void deveRetornarStringVaziaParaEntradaVazia() {
        // Testa o comportamento com uma string vazia.
        String texto = "";
        String comprimido = huffman.comprimir(texto);
        assertTrue(comprimido.isEmpty(), "A compressão de uma string vazia deveria resultar numa string vazia.");
    }

    @Test
    public void deveRetornarStringVaziaParaEntradaNula() {
        // Testa o comportamento com uma entrada nula.
        String texto = null;
        String comprimido = huffman.comprimir(texto);
        assertTrue(comprimido.isEmpty(), "A compressão de um valor nulo deveria resultar numa string vazia.");
    }
}
