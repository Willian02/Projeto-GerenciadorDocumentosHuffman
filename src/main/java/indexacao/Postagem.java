package indexacao;

/**
 * Representa uma "postagem" no índice invertido.
 * Contém o ID de um documento e a frequência de um termo nesse documento.
 */
public class Postagem {
    private int docId;
    private int frequencia;

    public Postagem(int docId) {
        this.docId = docId;
        this.frequencia = 1; // Começa com frequência 1
    }

    public int getDocId() {
        return docId;
    }

    public int getFrequencia() {
        return frequencia;
    }

    public void incrementarFrequencia() {
        this.frequencia++;
    }

    @Override
    public String toString() {
        return "Doc ID: " + docId + " (Freq: " + frequencia + ")";
    }
}
