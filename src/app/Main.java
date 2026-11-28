package app;

import excecoes.ItemIndisponivelException;
import excecoes.LimiteDeEmprestimosException;
import excecoes.NaoEncontradoException;
import java.util.Locale;
import java.util.Scanner;
import modelo.Biblioteca;
import modelo.DVD;
import modelo.Emprestimo;
import modelo.ItemAcervo;
import modelo.Livro;
import modelo.Revista;
import modelo.TipoUsuario;
import modelo.Usuario;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        int opcao = -1;
        do {
            System.out.println("\n=== SISTEMA DE BIBLIOTECA ===");
            System.out.println("1 - Cadastrar Livro");
            System.out.println("2 - Cadastrar Revista");
            System.out.println("3 - Cadastrar DVD");
            System.out.println("4 - Cadastrar Usuario");
            System.out.println("5 - Emprestar Item");
            System.out.println("6 - Devolver Item");
            System.out.println("7 - Listar Acervo");
            System.out.println("8 - Listar Emprestimos Ativos");
            System.out.println("9 - Listar Usuarios");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            String entrada = sc.nextLine().trim();
            try {
                opcao = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas numeros.");
                continue;
            }

            try {
                switch (opcao) {
                    case 1:
                        System.out.print("Codigo: ");
                        String codLivro = sc.nextLine().trim();
                        System.out.print("Titulo: ");
                        String titLivro = sc.nextLine().trim();
                        System.out.print("Autor: ");
                        String autor = sc.nextLine().trim();
                        System.out.print("ISBN: ");
                        String isbn = sc.nextLine().trim();
                        biblioteca.cadastrarItem(new Livro(codLivro, titLivro, autor, isbn));
                        System.out.println("Livro cadastrado.");
                        break;
                    case 2:
                        System.out.print("Codigo: ");
                        String codRev = sc.nextLine().trim();
                        System.out.print("Titulo: ");
                        String titRev = sc.nextLine().trim();
                        System.out.print("Edicao: ");
                        int edicao = Integer.parseInt(sc.nextLine().trim());
                        biblioteca.cadastrarItem(new Revista(codRev, titRev, edicao));
                        System.out.println("Revista cadastrada.");
                        break;
                    case 3:
                        System.out.print("Codigo: ");
                        String codDvd = sc.nextLine().trim();
                        System.out.print("Titulo: ");
                        String titDvd = sc.nextLine().trim();
                        System.out.print("Duracao (min): ");
                        int duracao = Integer.parseInt(sc.nextLine().trim());
                        biblioteca.cadastrarItem(new DVD(codDvd, titDvd, duracao));
                        System.out.println("DVD cadastrado.");
                        break;
                    case 4:
                        System.out.print("Nome: ");
                        String nome = sc.nextLine().trim();
                        System.out.print("Matricula: ");
                        String mat = sc.nextLine().trim();
                        System.out.print("Perfil (1 - ALUNO, 2 - PROFESSOR): ");
                        int perfilOp = Integer.parseInt(sc.nextLine().trim());
                        TipoUsuario perfil = (perfilOp == 2) ? TipoUsuario.PROFESSOR : TipoUsuario.ALUNO;
                        biblioteca.cadastrarUsuario(new Usuario(nome, mat, perfil));
                        System.out.println("Usuario cadastrado.");
                        break;
                    case 5:
                        System.out.print("Matricula do usuario: ");
                        String matEmp = sc.nextLine().trim();
                        System.out.print("Codigo do item: ");
                        String codEmp = sc.nextLine().trim();
                        Emprestimo emp = biblioteca.emprestar(matEmp, codEmp);
                        System.out.println("Emprestimo realizado. Devolucao prevista: " + emp.getDataPrevista());
                        break;
                    case 6:
                        System.out.print("Codigo do item: ");
                        String codDev = sc.nextLine().trim();
                        biblioteca.devolver(codDev);
                        System.out.println("Item devolvido.");
                        break;
                    case 7:
                        for (ItemAcervo item : biblioteca.listarAcervo()) {
                            System.out.println(item);
                        }
                        break;
                    case 8:
                        for (Emprestimo e : biblioteca.listarEmprestimosAtivos()) {
                            System.out.println(e);
                        }
                        break;
                    case 9:
                        for (Usuario u : biblioteca.listarUsuarios()) {
                            System.out.println(u);
                        }
                        break;
                    case 0:
                        System.out.println("Encerrando...");
                        break;
                    default:
                        System.out.println("Opcao invalida.");
                }
            } catch (NaoEncontradoException | ItemIndisponivelException | LimiteDeEmprestimosException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 0);

        sc.close();
    }
}