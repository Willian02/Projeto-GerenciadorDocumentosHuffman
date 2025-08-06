package app;

import core.Documento;
import core.ListaEncadeada;
import compressao.Huffman;
import persistencia.GerenciadorDeArquivos;
import indexacao.IndiceInvertido;
import indexacao.Postagem;
import indexacao.SuffixArray;
import ordenacao.AlgoritmosDeOrdenacao;
import arvores.AVLTree;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class SistemaDeBuscaApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaEncadeada<Documento> listaDeDocumentos = new ListaEncadeada<>();
        
        IndiceInvertido indice = new IndiceInvertido();
        GerenciadorDeArquivos gerenciador = new GerenciadorDeArquivos();
        AlgoritmosDeOrdenacao ordenador = new AlgoritmosDeOrdenacao();
        AVLTree<String> dicionarioDePalavras = new AVLTree<>();

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n===== Sistema de Gestão de Documentos =====");
            System.out.println("1 - Cadastrar novo documento");
            System.out.println("2 - Listar documentos");
            System.out.println("3 - Buscar por palavra-chave (com Relevância)");
            System.out.println("4 - Exibir Índice Invertido");
            System.out.println("5 - Listar docs (ordenados por nome)");
            System.out.println("6 - Comparar performance de ordenação");
            System.out.println("7 - Exibir Dicionário de Palavras (AVL)");
            System.out.println("8 - Buscar Padrão em Documento (Suffix Array)");
            System.out.println("9 - Encontrar Maior Substring Repetida (LCP Array)"); // Nova opção
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("[ERRO] Por favor, digite um número válido.");
                opcao = -1;
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do documento: ");
                    String nome = scanner.nextLine();
                    System.out.print("Digite o conteúdo do documento: ");
                    String conteudo = scanner.nextLine();
                    Documento novoDoc = new Documento(nome, conteudo);
                    listaDeDocumentos.inserir(novoDoc);
                    Huffman compressor = new Huffman();
                    String conteudoComprimido = compressor.comprimir(novoDoc.getConteudo());
                    gerenciador.salvarDocumento(novoDoc, conteudoComprimido);
                    indice.adicionarDocumento(novoDoc);
                    String[] palavras = conteudo.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", "").split("\\s+");
                    for (String palavra : palavras) {
                        if (!palavra.isEmpty()) {
                            dicionarioDePalavras.insert(palavra);
                        }
                    }
                    System.out.println("\n[!] Documento '" + nome + "' processado e salvo com sucesso!");
                    break;
                case 2:
                    System.out.println("\n--- Documentos em Memória (Ordem de Cadastro) ---");
                    listaDeDocumentos.mostrar();
                    break;
                case 3:
                    System.out.print("Digite a palavra que deseja buscar: ");
                    String palavraBusca = scanner.nextLine();
                    
                    List<Postagem> resultados = indice.buscar(palavraBusca);

                    if (resultados.isEmpty()) {
                        System.out.println("\nNenhum documento encontrado com a palavra '" + palavraBusca + "'.");
                    } else {
                        // CRIA O COMPARADOR PARA ORDENAR PELA MAIOR FREQUÊNCIA
                        Comparator<Postagem> comparadorPorFrequencia = Comparator.comparingInt(Postagem::getFrequencia).reversed();
                        
                        // USA O SEU HEAP SORT PARA ORDENAR OS RESULTADOS
                        ordenador.heapSort(resultados, comparadorPorFrequencia);
                        
                        System.out.println("\nPalavra '" + palavraBusca + "' encontrada. Resultados ordenados por relevância (Heap Sort):");
                        for (Postagem post : resultados) {
                            System.out.println("  - " + post);
                        }
                    }
                    break;
                case 4:
                    indice.exibirIndice();
                    break;
                case 5:
                    if (listaDeDocumentos.paraLista().isEmpty()) {
                        System.out.println("\nNão há documentos para ordenar.");
                    } else {
                        List<Documento> listaParaOrdenar = listaDeDocumentos.paraLista();
                        ordenador.quickSort(listaParaOrdenar, Comparator.comparing(Documento::getNome));
                        System.out.println("\n--- Documentos em Memória (Ordenados por Nome) ---");
                        for (Documento doc : listaParaOrdenar) {
                            System.out.println(doc.toString());
                        }
                    }
                    break;
                case 6:
                    System.out.println("\n--- Análise de Performance dos Algoritmos de Ordenação ---");
                    rodarAnaliseDePerformance(ordenador);
                    break;
                case 7:
                    System.out.println("\n--- Dicionário de Palavras do Sistema (Ordem Alfabética) ---");
                    dicionarioDePalavras.inOrder();
                    System.out.println();
                    break;
                case 8:
                    System.out.print("Digite o ID do documento no qual deseja buscar: ");
                    try {
                        int docId = Integer.parseInt(scanner.nextLine());
                        Documento docParaBuscar = listaDeDocumentos.buscarPorId(docId);

                        if (docParaBuscar == null) {
                            System.out.println("[ERRO] Documento com ID " + docId + " não encontrado.");
                            break;
                        }

                        System.out.println("Buscando no documento: '" + docParaBuscar.getNome() + "'");
                        System.out.print("Digite o padrão (substring) que deseja encontrar: ");
                        String padrao = scanner.nextLine();

                        if (padrao.isEmpty()) {
                            System.out.println("[AVISO] O padrão de busca não pode ser vazio.");
                            break;
                        }

                        SuffixArray suffixArray = new SuffixArray(docParaBuscar.getConteudo());
                        List<Integer> ocorrencias = suffixArray.search(padrao);

                        if (ocorrencias.isEmpty()) {
                            System.out.println("\nNenhuma ocorrência do padrão '" + padrao + "' encontrada.");
                        } else {
                            System.out.println("\nPadrão '" + padrao + "' encontrado " + ocorrencias.size() + " vez(es) na(s) seguinte(s) posição(ões): " + ocorrencias);
                            for (Integer index : ocorrencias) {
                                int fimDoTrecho = Math.min(index + 30, docParaBuscar.getConteudo().length());
                                System.out.println("  - Posição " + index + ": \"" + docParaBuscar.getConteudo().substring(index, fimDoTrecho) + "...\"");
                            }
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("[ERRO] ID inválido. Por favor, digite um número.");
                    }
                    break;
                case 9:
                    System.out.print("Digite o ID do documento para analisar: ");
                    try {
                        int docId = Integer.parseInt(scanner.nextLine());
                        Documento docParaAnalisar = listaDeDocumentos.buscarPorId(docId);

                        if (docParaAnalisar == null) {
                            System.out.println("[ERRO] Documento com ID " + docId + " não encontrado.");
                            break;
                        }

                        // Cria o Suffix Array (que também cria o LCP Array)
                        SuffixArray suffixArray = new SuffixArray(docParaAnalisar.getConteudo());
                        String maiorSubstring = suffixArray.maiorSubstringRepetida();

                        System.out.println("\nAnálise do documento: '" + docParaAnalisar.getNome() + "'");
                        System.out.println("A maior substring repetida é: \"" + maiorSubstring + "\"");

                    } catch (NumberFormatException e) {
                        System.out.println("[ERRO] ID inválido. Por favor, digite um número.");
                    }
                    break;

                case 0:
                    System.out.println("\nSaindo do sistema...");
                    break;
                default:
                    System.out.println("\n[ERRO] Opção inválida! Tente novamente.");
                    break;
            }
        }
        scanner.close();
    }
    
    private static void rodarAnaliseDePerformance(AlgoritmosDeOrdenacao ordenador) {
        int tamanho = 5000;
        System.out.println("Gerando lista com " + tamanho + " documentos para o teste...");
        List<Documento> listaOriginal = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i < tamanho; i++) {
            listaOriginal.add(new Documento("Doc " + random.nextInt(tamanho * 10), "conteudo"));
        }

        Comparator<Documento> comparador = Comparator.comparing(Documento::getNome);

        List<Documento> listaCopiada1 = new ArrayList<>(listaOriginal);
        long inicio = System.nanoTime();
        ordenador.selectionSort(listaCopiada1, comparador);
        long fim = System.nanoTime();
        System.out.printf("Selection Sort: %.3f ms%n", (fim - inicio) / 1_000_000.0);

        List<Documento> listaCopiada2 = new ArrayList<>(listaOriginal);
        inicio = System.nanoTime();
        ordenador.mergeSort(listaCopiada2, comparador);
        fim = System.nanoTime();
        System.out.printf("Merge Sort:     %.3f ms%n", (fim - inicio) / 1_000_000.0);

        List<Documento> listaCopiada3 = new ArrayList<>(listaOriginal);
        inicio = System.nanoTime();
        ordenador.quickSort(listaCopiada3, comparador);
        fim = System.nanoTime();
        System.out.printf("Quick Sort:     %.3f ms%n", (fim - inicio) / 1_000_000.0);

        List<Documento> listaCopiada4 = new ArrayList<>(listaOriginal);
        inicio = System.nanoTime();
        ordenador.heapSort(listaCopiada4, comparador);
        fim = System.nanoTime();
        System.out.printf("Heap Sort:      %.3f ms%n", (fim - inicio) / 1_000_000.0);

        System.out.println("\nAnálise concluída. Resultados mostram o tempo para ordenar " + tamanho + " documentos.");
    }
}
