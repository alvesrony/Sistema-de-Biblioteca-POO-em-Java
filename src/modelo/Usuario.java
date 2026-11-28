package modelo;

public class Usuario {
    private String nome;
    private String matricula;
    private TipoUsuario perfil;
    private int emprestimosAtivos;

    public Usuario(String nome, String matricula, TipoUsuario perfil) {
        if (nome == null || nome.trim().isEmpty() || nome.trim().matches("\\d+")) {
            throw new IllegalArgumentException("Nome de usuario invalido.");
        }
        if (matricula == null || !matricula.trim().matches("\\d+")) {
            throw new IllegalArgumentException("Matricula deve conter apenas numeros.");
        }
        this.nome = nome.trim();
        this.matricula = matricula.trim();
        this.perfil = perfil;
        this.emprestimosAtivos = 0;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public TipoUsuario getPerfil() {
        return perfil;
    }

    public int getEmprestimosAtivos() {
        return emprestimosAtivos;
    }

    public boolean podePegarEmprestimo() {
        return emprestimosAtivos < perfil.getLimiteEmprestimos();
    }

    public void incrementarEmprestimos() {
        emprestimosAtivos++;
    }

    public void decrementarEmprestimos() {
        if (emprestimosAtivos > 0) {
            emprestimosAtivos--;
        }
    }

    @Override
    public String toString() {
        return nome + " (Mat: " + matricula + ", Perfil: " + perfil + ", Emprestimos: "
                + emprestimosAtivos + "/" + perfil.getLimiteEmprestimos() + ")";
    }
}