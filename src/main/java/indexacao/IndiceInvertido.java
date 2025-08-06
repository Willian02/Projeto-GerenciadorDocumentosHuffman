package indexacao;

import core.Documento;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class IndiceInvertido {

    // A estrutura agora mapeia uma Palavra para uma Lista de Postagens (DocID + Frequência)
    private Map<String, List<Postagem>> indice = new HashMap<>();

    /**
     * Adiciona um documento ao índice, agora contabilizando a frequência das palavras.
     * @param doc O documento a ser indexado.
     */
    public void adicionarDocumento(Documento doc) {
        String conteudo = doc.getConteudo();
        Integer idDocumento = doc.getId();

        String textoLimpo = conteudo.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", "");
        String[] palavras = textoLimpo.split("\\s+");

        for (String palavra : palavras) {
            if (palavra.isEmpty()) continue;

            // Pega a lista de postagens para a palavra atual. Se não existir, cria uma nova.
            List<Postagem> listaDePostagens = indice.getOrDefault(palavra, new ArrayList<>());

            // Verifica se já existe uma postagem para este documento
            Optional<Postagem> postagemExistente = listaDePostagens.stream()
                .filter(p -> p.getDocId() == idDocumento)
                .findFirst();
            
            if (postagemExistente.isPresent()) {
                // Se já existe, apenas incrementa a frequência
                postagemExistente.get().incrementarFrequencia();
            } else {
                // Se não existe, cria uma nova postagem e adiciona à lista
                listaDePostagens.add(new Postagem(idDocumento));
            }

            indice.put(palavra, listaDePostagens);
        }
    }

    /**
     * Busca por uma palavra no índice.
     * @param palavra A palavra a ser buscada.
     * @return Uma lista de Postagens (DocID + Frequência), ou uma lista vazia.
     */
    public List<Postagem> buscar(String palavra) {
        String palavraLimpa = palavra.toLowerCase().trim();
        return indice.getOrDefault(palavraLimpa, new ArrayList<>());
    }

    public void exibirIndice() {
        System.out.println("\n--- Índice Invertido (com Frequência) ---");
        if (indice.isEmpty()) {
            System.out.println("O índice está vazio.");
            return;
        }
        for (Map.Entry<String, List<Postagem>> entry : indice.entrySet()) {
            System.out.println("Palavra: '" + entry.getKey() + "' -> " + entry.getValue());
        }
    }
}
