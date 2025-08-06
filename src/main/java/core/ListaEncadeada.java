package core; // ou o pacote que você preferir

public class ListaEncadeada<T> {
    Nodo<T> cabecao = null;

    /**
     * Insere um novo elemento no final da lista.
     */
    public void inserir(T dado){
        Nodo<T> novoNodo = new Nodo<>(dado);

        if (cabecao == null){
            cabecao = novoNodo;
            return;
        }

        // Correção: a variável 'temp' também precisa ser do tipo genérico
        Nodo<T> temp = cabecao;
        while (temp.proximo != null){
            temp = temp.proximo;
        }
        temp.proximo = novoNodo;
    }

    /**
     * Mostra todos os elementos da lista no console.
     */
    public void mostrar() {
        Nodo<T> temp = cabecao;
        if (temp == null) {
            System.out.println("A lista está vazia.");
            return;
        }
        while (temp != null){
            // Usa o método toString() do objeto guardado no 'dado'
            System.out.println(temp.dado.toString());
            temp = temp.proximo;
        }
    }

    /**
     * Remove um elemento da lista.
     * A comparação agora é feita com o método .equals()
     */
    public void remover(T dado) {
        if (cabecao == null) return;

        // Caso o elemento a ser removido seja o primeiro
        if (cabecao.dado.equals(dado)){
            cabecao = cabecao.proximo;
            return;
        }

        Nodo<T> temp = cabecao;
        Nodo<T> anterior = null;

        // Procura o elemento na lista
        while (temp != null && !temp.dado.equals(dado)){
            anterior = temp;
            temp = temp.proximo;
        }

        // Se encontrou o elemento, remove
        if (temp != null) {
            anterior.proximo = temp.proximo;
        }
    }

    /**
     * Método para inserir múltiplos dados de uma vez.
     * Adaptado para receber um array do tipo genérico T.
     */
    public void inserir(T[] dados) {
        for (T dado : dados){
            this.inserir(dado);
        }
    }

    /**
     * Inverte a ordem dos elementos da lista.
     * A lógica permanece a mesma, apenas os tipos são atualizados.
     */
    public void reverter() {
        Nodo<T> corrente = cabecao, proximo = null, anterior = null;

        while (corrente != null){
            proximo = corrente.proximo;
            corrente.proximo = anterior;
            anterior = corrente;
            corrente = proximo;
        }
        cabecao = anterior;
    }

    /**
     * Converte esta ListaEncadeada para uma java.util.ArrayList.
     * Isso facilita o uso com outras bibliotecas e algoritmos do Java.
     * @return Uma ArrayList contendo todos os elementos da lista.
     */
    public java.util.List<T> paraLista() {
        java.util.List<T> listaJava = new java.util.ArrayList<>();
        Nodo<T> temp = cabecao;
        while (temp != null) {
            listaJava.add(temp.dado);
            temp = temp.proximo;
        }
        return listaJava;
    }

        /**
     * Busca um documento na lista pelo seu ID.
     * @param id O ID do documento a ser procurado.
     * @return O Documento se encontrado, ou null se não existir.
     */
    public Documento buscarPorId(int id) {
        Nodo<T> temp = cabecao;
        while (temp != null) {
            // Verifica se o dado é uma instância de Documento antes de fazer o cast
            if (temp.dado instanceof Documento) {
                Documento doc = (Documento) temp.dado;
                if (doc.getId() == id) {
                    return doc;
                }
            }
            temp = temp.proximo;
        }
        return null; // Retorna nulo se não encontrar
    }
}