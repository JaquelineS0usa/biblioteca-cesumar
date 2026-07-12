package model;

/**
 * Classe de modelo (Model) que representa um Livro do acervo.
 * Contém apenas dados e getters/setters, seguindo o padrão MVC.
 */
public class Livro {

    private int id;
    private String titulo;
    private String autor;
    private int ano;
    private String isbn;

    public Livro() {
    }

    public Livro(int id, String titulo, String autor, int ano, String isbn) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.isbn = isbn;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
