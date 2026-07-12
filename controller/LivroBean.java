package controller;

import jakarta.faces.bean.ManagedBean;
import jakarta.faces.bean.RequestScoped;
import jakarta.faces.context.FacesContext;
import model.Livro;
import model.LivroDAO;

/**
 * Managed Bean JSF responsável pelo cadastro de livro via interface .xhtml.
 * Faz a ponte entre a tela JSF (View) e o DAO (Model), atuando como Controller.
 */
@ManagedBean(name = "livroBean")
@RequestScoped
public class LivroBean {

    private String titulo;
    private String autor;
    private Integer ano;
    private String isbn;

    private final LivroDAO dao = LivroDAO.getInstance();

    /** Ação chamada pelo botão "Salvar" da tela JSF. */
    public String salvar() {
        String erro = validar();
        if (erro != null) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new jakarta.faces.application.FacesMessage(erro));
            return null; // permanece na mesma página mostrando o erro
        }
        dao.inserir(new Livro(0, titulo.trim(), autor.trim(), ano, isbn.trim()));
        return "listar?faces-redirect=false"; // navega para a listagem (JSP)
    }

    private String validar() {
        if (titulo == null || titulo.trim().isEmpty()) return "Título é obrigatório.";
        if (autor == null || autor.trim().isEmpty()) return "Autor é obrigatório.";
        if (ano == null || ano < 1450 || ano > 2100) return "Ano inválido.";
        if (isbn == null || !isbn.trim().matches("\\d{3}-\\d{10}")) return "ISBN inválido.";
        if (dao.existeIsbn(isbn.trim())) return "ISBN já cadastrado.";
        return null;
    }

    // Getters e setters (obrigatórios para o JSF fazer o binding dos campos)
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public Integer getAno() { return ano; }
    public void setAno(Integer ano) { this.ano = ano; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
}
