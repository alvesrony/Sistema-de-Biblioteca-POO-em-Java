package modelo;

import excecoes.ItemIndisponivelException;
import excecoes.LimiteDeEmprestimosException;
import excecoes.NaoEncontradoException;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<ItemAcervo> itens = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public boolean existeItem(String codigo) {
        for (ItemAcervo item : itens) {
            if (item.getCodigo().equalsIgnoreCase(codigo)) {
                return true;
            }
        }
        return false;
    }

    public boolean existeUsuario(String matricula) {
        for (Usuario usuario : usuarios) {
            if (usuario.getMatricula().equalsIgnoreCase(matricula)) {
                return true;
            }
        }
        return false;
    }

    public void cadastrarItem(ItemAcervo item) {
        if (existeItem(item.getCodigo())) {
            throw new IllegalArgumentException("Ja existe um item com o codigo: " + item.getCodigo());
        }
        itens.add(item);
    }

    public void cadastrarUsuario(Usuario usuario) {
        if (existeUsuario(usuario.getMatricula())) {
            throw new IllegalArgumentException("Ja existe um usuario com a matricula: " + usuario.getMatricula());
        }
        usuarios.add(usuario);
    }

    public List<ItemAcervo> getItens() {
        return itens;
    }

    public List<Usuario> listarUsuarios() {
        return usuarios;
    }

    public ItemAcervo buscarItem(String codigo) throws NaoEncontradoException {
        for (ItemAcervo item : itens) {
            if (item.getCodigo().equalsIgnoreCase(codigo)) {
                return item;
            }
        }
        throw new NaoEncontradoException("Item nao encontrado com codigo: " + codigo);
    }

    public Usuario buscarUsuario(String matricula) throws NaoEncontradoException {
        for (Usuario usuario : usuarios) {
            if (usuario.getMatricula().equalsIgnoreCase(matricula)) {
                return usuario;
            }
        }
        throw new NaoEncontradoException("Usuario nao encontrado com matricula: " + matricula);
    }

    public Emprestimo emprestar(String matricula, String codigoItem)
            throws NaoEncontradoException, ItemIndisponivelException, LimiteDeEmprestimosException {
        Usuario usuario = buscarUsuario(matricula);
        ItemAcervo item = buscarItem(codigoItem);

        if (!usuario.podePegarEmprestimo()) {
            throw new LimiteDeEmprestimosException(
                    "Usuario atingiu o limite de emprestimos (" + usuario.getPerfil().getLimiteEmprestimos() + ").");
        }

        item.emprestar();
        usuario.incrementarEmprestimos();

        Emprestimo emprestimo = new Emprestimo(usuario, item);
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    public void devolver(String codigoItem) throws NaoEncontradoException {
        ItemAcervo item = buscarItem(codigoItem);
        Emprestimo encontrado = null;

        for (Emprestimo e : emprestimos) {
            if (e.isAtivo() && e.getItem().getCodigo().equalsIgnoreCase(codigoItem)) {
                encontrado = e;
                break;
            }
        }

        if (encontrado == null) {
            throw new NaoEncontradoException("Nao ha emprestimo ativo para o item: " + codigoItem);
        }

        encontrado.finalizar();
        encontrado.getUsuario().decrementarEmprestimos();
        item.devolver();
    }

    public List<ItemAcervo> listarAcervo() {
        return itens;
    }

    public List<Emprestimo> listarEmprestimosAtivos() {
        List<Emprestimo> ativos = new ArrayList<>();
        for (Emprestimo e : emprestimos) {
            if (e.isAtivo()) {
                ativos.add(e);
            }
        }
        return ativos;
    }
}