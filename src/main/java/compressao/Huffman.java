package compressao;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Huffman {

    // Guarda o mapa de 'char' para seu código binário 'String' (ex: 'a' -> "01")
    private Map<Character, String> mapaDeCodigos = new HashMap<>();
    
    // Guarda a referência para a raiz da árvore de Huffman.
    // Isso é crucial para a descompressão.
    private HuffmanNode raizDaArvore;

    /**
     * Etapa 1: Conta a frequência de cada caractere no texto.
     * @param texto O texto original.
     * @return Um Mapa onde a chave é o caractere e o valor é sua frequência.
     */
    private Map<Character, Integer> contarFrequencias(String texto) {
        Map<Character, Integer> mapa = new HashMap<>();
        for (char caractere : texto.toCharArray()) {
            // .getOrDefault é um jeito fácil de incrementar o contador
            mapa.put(caractere, mapa.getOrDefault(caractere, 0) + 1);
        }
        return mapa;
    }

    /**
     * Etapa 2: Constrói a Árvore de Huffman usando uma Fila de Prioridade.
     * @param mapaDeFrequencias O mapa gerado na Etapa 1.
     * @return O nó raiz da árvore de Huffman completa.
     */
    private HuffmanNode construirArvore(Map<Character, Integer> mapaDeFrequencias) {
        // PriorityQueue ordena os HuffmanNode automaticamente pela menor frequência
        // porque implementamos a interface Comparable em HuffmanNode.
        PriorityQueue<HuffmanNode> filaDePrioridade = new PriorityQueue<>();
        
        // Adiciona um nó folha para cada caractere na fila
        for (Map.Entry<Character, Integer> entry : mapaDeFrequencias.entrySet()) {
            filaDePrioridade.add(new HuffmanNode(entry.getKey(), entry.getValue()));
        }

        // O loop continua até que sobre apenas um nó na fila: a raiz da árvore.
        while (filaDePrioridade.size() > 1) {
            // Remove os dois nós com as menores frequências
            HuffmanNode esquerda = filaDePrioridade.poll();
            HuffmanNode direita = filaDePrioridade.poll();

            // Cria um novo nó interno que é o "pai" dos dois nós removidos.
            // O caractere dele é nulo ('\0') e sua frequência é a soma dos filhos.
            int frequenciaPai = esquerda.frequencia + direita.frequencia;
            HuffmanNode pai = new HuffmanNode('\0', frequenciaPai);
            pai.esquerda = esquerda;
            pai.direita = direita;

            // Adiciona o novo nó pai de volta na fila
            filaDePrioridade.add(pai);
        }
        
        // O último nó que sobrou é a raiz da árvore
        return filaDePrioridade.poll();
    }

    /**
     * Etapa 3: Gera os códigos para cada caractere percorrendo a árvore.
     * Este método é recursivo e cumpre o item 5.3 do trabalho.
     * @param no O nó atual na travessia (começa com a raiz).
     * @param codigo O código binário construído até agora.
     */
    private void gerarCodigos(HuffmanNode no, String codigo) {
        if (no == null) {
            return;
        }

        // Se o nó é uma folha, ele representa um caractere.
        // Guardamos o caractere e o código binário correspondente no mapa.
        if (no.isFolha()) {
            mapaDeCodigos.put(no.caractere, codigo.isEmpty() ? "0" : codigo);
            return;
        }

        // Se não é folha, continua a travessia.
        // Vai para a esquerda, adiciona "0" ao código.
        gerarCodigos(no.esquerda, codigo + "0");
        // Vai para a direita, adiciona "1" ao código.
        gerarCodigos(no.direita, codigo + "1");
    }

    /**
     * Método público principal que executa todo o processo de compressão.
     * @param texto O conteúdo original do documento.
     * @return Uma string de "0"s e "1"s representando o texto comprimido.
     */
    public String comprimir(String texto) {
        if (texto == null || texto.isEmpty()) {
            return "";
        }
        
        // 1. Contar Frequências
        Map<Character, Integer> mapaDeFrequencias = contarFrequencias(texto);

        // 2. Construir a Árvore de Huffman
        this.raizDaArvore = construirArvore(mapaDeFrequencias);

        // 3. Gerar os Códigos
        gerarCodigos(this.raizDaArvore, "");

        // 4. Montar a string comprimida
        StringBuilder builder = new StringBuilder();
        for (char caractere : texto.toCharArray()) {
            builder.append(mapaDeCodigos.get(caractere));
        }
        
        return builder.toString();
    }
    
    // Futuramente, você irá implementar o método de descompressão.
    // public String descomprimir(String dadosComprimidos) { ... }
}