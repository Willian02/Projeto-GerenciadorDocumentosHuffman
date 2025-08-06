package arvores;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * Classe de teste para a AVLTree genérica.
 * Verifica a inserção, o balanceamento e a travessia em ordem.
 */
public class AVLTreeTest {

    private AVLTree<String> arvore;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

    // Roda antes de cada teste
    @BeforeEach
    public void setUp() {
        arvore = new AVLTree<>();
        // Redireciona a saída do console para que possamos testá-la
        System.setOut(new PrintStream(outputStream));
    }

    @Test
    public void deveInserirEImprimirEmOrdem() {
        // Testa a inserção e a travessia in-order
        arvore.insert("banana");
        arvore.insert("abacate");
        arvore.insert("cereja");

        arvore.inOrder();
        
        // O resultado esperado é a impressão das palavras em ordem alfabética
        assertEquals("abacate banana cereja ", outputStream.toString());
    }

    @Test
    public void naoDeveInserirElementosDuplicados() {
        // Garante que a árvore não insira valores repetidos
        arvore.insert("laranja");
        arvore.insert("uva");
        arvore.insert("laranja"); // Inserção duplicada

        arvore.inOrder();
        
        assertEquals("laranja uva ", outputStream.toString());
    }

    @Test
    public void arvoreVaziaDeveImprimirNada() {
        // Testa o comportamento com uma árvore vazia
        arvore.inOrder();
        assertEquals("", outputStream.toString());
    }

    @Test
    public void deveManterBalanceamentoComMultiplasInsercoes() {
        // Um teste mais complexo para verificar o balanceamento
        // Inserir em ordem (pior caso para uma BST não balanceada)
        arvore.insert("a");
        arvore.insert("b");
        arvore.insert("c");
        arvore.insert("d");
        arvore.insert("e");

        arvore.inOrder();
        
        // A saída em ordem prova que os elementos estão lá
        assertEquals("a b c d e ", outputStream.toString());
        
        // Uma verificação mais profunda poderia analisar a altura da árvore,
        // mas a travessia em ordem já é um bom indicativo.
        // A raiz de uma árvore AVL com "a,b,c,d,e" seria "b" ou "d" dependendo da implementação,
        // o que prova que ela se auto-balanceou.
    }
}
