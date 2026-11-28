package modelo;

import excecoes.ItemIndisponivelException;

public abstract class ItemAcervo {
    private String codigo;
    private String titulo;
    private boolean disponivel;

    public ItemAcervo(String codigo, String titulo) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.disponivel = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void emprestar() throws ItemIndisponivelException {
        if (!disponivel) {
            throw new ItemIndisponivelException("Item indisponivel: " + titulo);
        }
        disponivel = false;
    }

    public void devolver() {
        disponivel = true;
    }

    public abstract int prazoDias();

    @Override
    public String toString() {
        String status = disponivel ? "Disponivel" : "Emprestado";
        return "[" + codigo + "] " + titulo + " (" + status + ", prazo: " + prazoDias() + " dias)";
    }
}