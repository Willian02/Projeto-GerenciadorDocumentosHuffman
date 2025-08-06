package core; // Garante que a classe está no pacote 'core'

import java.time.LocalDateTime;

/**
 * Representa um documento no sistema.
 * Esta classe DEVE estar em um arquivo chamado "Documento.java".
 */
public class Documento { // A classe é 'public' e se chama 'Documento'

    private int id;
    private String nome;
    private String conteudo;
    private LocalDateTime dataCriacao;
    private static int proximoId = 1; // Usado para gerar IDs únicos automaticamente

    public Documento(String nome, String conteudo) {
        this.id = proximoId++;
        this.nome = nome;
        this.conteudo = conteudo;
        this.dataCriacao = LocalDateTime.now();
    }

    // Métodos "getters" para acessar os dados do documento de fora da classe
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getConteudo() {
        return conteudo;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    /**
     * Define como o objeto Documento será exibido como texto.
     * Usado pelo método mostrar() da sua ListaEncadeada.
     */
    @Override
    public String toString() {
        return "ID: " + id + ", Nome: '" + nome + "'";
    }
}