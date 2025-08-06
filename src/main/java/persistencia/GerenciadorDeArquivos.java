package persistencia;

import core.Documento; // Importa nossa classe Documento

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class GerenciadorDeArquivos {

    private static final String PASTA_DOCUMENTOS = "documentos_comprimidos";
    private static final String ARQUIVO_INDICE = PASTA_DOCUMENTOS + "/index.txt";

    /**
     * Construtor que garante que a pasta de documentos exista.
     */
    public GerenciadorDeArquivos() {
        File pasta = new File(PASTA_DOCUMENTOS);
        if (!pasta.exists()) {
            pasta.mkdirs(); // Cria a pasta se ela não existir
        }
    }

    /**
     * Salva o conteúdo comprimido de um documento em um arquivo
     * e atualiza o arquivo de índice com os metadados.
     * @param doc O documento original, para pegar o ID e o nome.
     * @param conteudoComprimido A string de bits gerada por Huffman.
     */
    public void salvarDocumento(Documento doc, String conteudoComprimido) {
        String nomeArquivo = doc.getId() + ".huff"; // Ex: "1.huff", "2.huff"
        String caminhoArquivo = PASTA_DOCUMENTOS + "/" + nomeArquivo;

        try {
            // 1. Salva o conteúdo comprimido no seu próprio arquivo
            PrintWriter writer = new PrintWriter(new FileWriter(caminhoArquivo));
            writer.print(conteudoComprimido);
            writer.close();

            // 2. Adiciona uma entrada no arquivo de índice
            String linhaIndice = doc.getId() + ";" + doc.getNome() + ";" + nomeArquivo + "\n";
            Files.write(Paths.get(ARQUIVO_INDICE), linhaIndice.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);

            System.out.println("    -> Documento salvo em: " + caminhoArquivo);
            System.out.println("    -> Índice atualizado em: " + ARQUIVO_INDICE);

        } catch (IOException e) {
            System.err.println("[ERRO] Falha ao salvar o documento: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Futuramente, você terá um método para carregar os documentos
    // public ListaEncadeada<Documento> carregarDocumentos() { ... }
}