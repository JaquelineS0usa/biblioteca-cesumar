package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Livro;
import model.LivroDAO;

import java.io.IOException;

/**
 * Servlet responsável por controlar as requisições relacionadas a Livro
 * (Controller do padrão MVC). Trata listagem, cadastro (POST) e exclusão.
 */
@WebServlet("/livros")
public class LivroServlet extends HttpServlet {

    private final LivroDAO dao = LivroDAO.getInstance();

    /** Trata ações via GET: listar e deletar. */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if (action == null || action.equals("listar")) {
            req.setAttribute("livros", dao.listarTodos());
            req.getRequestDispatcher("/view/listar.jsp").forward(req, resp);

        } else if (action.equals("deletar")) {
            String idParam = req.getParameter("id");
            try {
                int id = Integer.parseInt(idParam);
                dao.removerPorId(id);
            } catch (NumberFormatException e) {
                // ID inválido: ignora a remoção e apenas retorna à listagem
            }
            resp.sendRedirect("livros?action=listar");
        }
    }

    /** Trata o cadastro de um novo livro (submissão do formulário). */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String titulo = req.getParameter("titulo");
        String autor = req.getParameter("autor");
        String anoParam = req.getParameter("ano");
        String isbn = req.getParameter("isbn");

        String erro = validar(titulo, autor, anoParam, isbn);

        if (erro != null) {
            // Reenvia para o formulário mostrando a mensagem de erro
            req.setAttribute("erro", erro);
            req.getRequestDispatcher("/view/cadastrar.jsp").forward(req, resp);
            return;
        }

        int ano = Integer.parseInt(anoParam.trim());
        dao.inserir(new Livro(0, titulo.trim(), autor.trim(), ano, isbn.trim()));
        resp.sendRedirect("livros?action=listar");
    }

    /**
     * Valida os dados recebidos do formulário.
     * Retorna uma mensagem de erro, ou null se estiver tudo correto.
     */
    private String validar(String titulo, String autor, String anoParam, String isbn) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return "O campo Título é obrigatório.";
        }
        if (autor == null || autor.trim().isEmpty()) {
            return "O campo Autor é obrigatório.";
        }
        if (anoParam == null || anoParam.trim().isEmpty()) {
            return "O campo Ano é obrigatório.";
        }
        int ano;
        try {
            ano = Integer.parseInt(anoParam.trim());
        } catch (NumberFormatException e) {
            return "O Ano deve ser um número válido.";
        }
        if (ano < 1450 || ano > 2100) {
            return "O Ano informado é inválido.";
        }
        if (isbn == null || !isbn.trim().matches("\\d{3}-\\d{10}")) {
            return "ISBN inválido. Use o formato 000-0000000000.";
        }
        if (dao.existeIsbn(isbn.trim())) {
            return "Já existe um livro cadastrado com esse ISBN.";
        }
        return null;
    }
}
