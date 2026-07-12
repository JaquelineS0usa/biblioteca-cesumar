package model;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Classe de acesso a dados (DAO) do Livro.
 * Simula um banco de dados em memória usando uma lista estática (Singleton),
 * já que a atividade não exige persistência em banco real.
 */
public class LivroDAO {

    // Única instância da classe (padrão Singleton)
    private static final LivroDAO INSTANCE = new LivroDAO();

    // "Tabela" em memória
    private final List<Livro> livros = new ArrayList<>();

    // Gerador de IDs sequenciais, thread-safe
    private final AtomicInteger counter = new AtomicInteger(1);

    // Construtor privado: impede criar novas instâncias fora da classe
    private LivroDAO() {
        // Dados iniciais apenas para demonstração em tela
        inserir(new Livro(0, "Clean Code", "Robert C. Martin", 2008, "978-0132350884"));
        inserir(new Livro(0, "Design Patterns", "Gang of Four", 1994, "978-0201633610"));
    }

    public static LivroDAO getInstance() {
        return INSTANCE;
    }

    /** Insere um novo livro, atribuindo um ID automático. */
    public void inserir(Livro livro) {
        livro.setId(counter.getAndIncrement());
        livros.add(livro);
    }

    /** Retorna uma cópia da lista de livros (evita alteração externa direta). */
    public List<Livro> listarTodos() {
        return new ArrayList<>(livros);
    }

    /** Remove um livro pelo ID. Retorna true se algum item foi removido. */
    public boolean removerPorId(int id) {
        return livros.removeIf(l -> l.getId() == id);
    }

    /** Remove um livro pelo ISBN (segunda forma de exclusão exigida). */
    public boolean removerPorIsbn(String isbn) {
        return livros.removeIf(l -> l.getIsbn().equals(isbn));
    }

    /** Verifica se já existe um livro com o mesmo ISBN, para evitar duplicidade. */
    public boolean existeIsbn(String isbn) {
        return livros.stream().anyMatch(l -> l.getIsbn().equals(isbn));
    }
}
