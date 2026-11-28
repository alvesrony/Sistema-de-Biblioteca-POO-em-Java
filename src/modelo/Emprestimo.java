package modelo;

import java.time.LocalDate;

public class Emprestimo {
    private Usuario usuario;
    private ItemAcervo item;
    private LocalDate dataRetirada;
    private LocalDate dataPrevista;
    private boolean ativo;

    public Emprestimo(Usuario usuario, ItemAcervo item) {
        this.usuario = usuario;
        this.item = item;
        this.dataRetirada = LocalDate.now();
        this.dataPrevista = dataRetirada.plusDays(item.prazoDias());
        this.ativo = true;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public ItemAcervo getItem() {
        return item;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public LocalDate getDataPrevista() {
        return dataPrevista;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void finalizar() {
        this.ativo = false;
    }

    @Override
    public String toString() {
        return "Item: " + item.getTitulo() + " [" + item.getCodigo() + "] | Usuario: "
                + usuario.getNome() + " | Retirada: " + dataRetirada + " | Prevista: " + dataPrevista;
    }
}