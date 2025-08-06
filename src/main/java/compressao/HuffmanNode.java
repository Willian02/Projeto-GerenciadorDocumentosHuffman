package compressao; // Informa que esta classe pertence ao pacote 'compressao'

/**
 * Esta classe representa um nó na árvore de Huffman.
 * Pode ser tanto uma folha (com um caractere e sua frequência)
 * quanto um nó interno (com a soma das frequências dos seus filhos).
 *
 * "implements Comparable<HuffmanNode>" é a parte mais importante aqui.
 * Isso permite que o Java saiba como comparar dois HuffmanNodes.
 * A Fila de Prioridade (PriorityQueue) que usaremos depois precisa disso
 * para manter os nós com a menor frequência na frente.
 */
public class HuffmanNode implements Comparable<HuffmanNode> {

    // Atributos do nó
    public int frequencia;      // Guarda a frequência do caractere (ou a soma das frequências dos filhos)
    public char caractere;       // O caractere em si (ex: 'a', 'b', 'c'). Se for um nó interno, não é usado.
    public HuffmanNode esquerda;  // O filho da esquerda na árvore
    public HuffmanNode direita;   // O filho da direita na árvore

    /**
     * Construtor do nó.
     */
    public HuffmanNode(char caractere, int frequencia) {
        this.caractere = caractere;
        this.frequencia = frequencia;
        this.esquerda = null; // Um nó novo sempre começa sem filhos
        this.direita = null;
    }

    /**
     * Um método útil para verificar se um nó é uma folha (ou seja, não tem filhos).
     * Um nó folha sempre representa um caractere real do texto.
     * @return true se for uma folha, false caso contrário.
     */
    public boolean isFolha() {
        return this.esquerda == null && this.direita == null;
    }

    /**
     * Este é o método que o "implements Comparable" nos obriga a criar.
     * É aqui que definimos a regra de ordenação.
     * A Fila de Prioridade vai usar este método para decidir quem tem maior prioridade.
     * @param outroNo O outro nó com o qual estamos comparando.
     * @return Um número negativo se a frequência deste nó for menor,
     * positivo se for maior, e zero se forem iguais.
     */
    @Override
    public int compareTo(HuffmanNode outroNo) {
        // A conta 'this.frequencia - outroNo.frequencia' faz exatamente isso.
        // Garante que a fila ordene do menor para o maior.
        return this.frequencia - outroNo.frequencia;
    }
}