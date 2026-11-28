package app;

import excecoes.ItemIndisponivelException;
import excecoes.LimiteDeEmprestimosException;
import excecoes.NaoEncontradoException;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import modelo.Biblioteca;
import modelo.DVD;
import modelo.Emprestimo;
import modelo.ItemAcervo;
import modelo.Livro;
import modelo.Revista;
import modelo.TipoUsuario;
import modelo.Usuario;

public class JanelaBiblioteca {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        JFrame janela = new JFrame("Sistema de Biblioteca");
        janela.setSize(580, 440);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane abas = new JTabbedPane();

        JPanel painelItens = new JPanel(new BorderLayout(6, 6));
        JPanel formItem = new JPanel(new GridLayout(5, 2, 6, 6));
        JComboBox<String> comboTipo = new JComboBox<>(new String[]{"Livro", "Revista", "DVD"});
        JTextField campoCodItem = new JTextField();
        JTextField campoTitulo = new JTextField();
        JTextField campoExtra1 = new JTextField();
        JTextField campoExtra2 = new JTextField();

        formItem.add(new JLabel("Tipo:"));
        formItem.add(comboTipo);
        formItem.add(new JLabel("Codigo:"));
        formItem.add(campoCodItem);
        formItem.add(new JLabel("Titulo:"));
        formItem.add(campoTitulo);
        formItem.add(new JLabel("Autor / Edicao / Duracao:"));
        formItem.add(campoExtra1);
        formItem.add(new JLabel("ISBN (se Livro):"));
        formItem.add(campoExtra2);

        JTextArea areaAcervo = new JTextArea();
        areaAcervo.setEditable(false);

        JPanel botoesItem = new JPanel();
        JButton btnAddItem = new JButton("Cadastrar Item");
        JButton btnListItem = new JButton("Listar Acervo");
        botoesItem.add(btnAddItem);
        botoesItem.add(btnListItem);

        btnAddItem.addActionListener(e -> {
            String tipo = (String) comboTipo.getSelectedItem();
            String cod = campoCodItem.getText().trim();
            String tit = campoTitulo.getText().trim();
            String ex1 = campoExtra1.getText().trim();
            String ex2 = campoExtra2.getText().trim();

            if (cod.isBlank() || tit.isBlank()) {
                JOptionPane.showMessageDialog(janela, "Informe codigo e titulo.");
                return;
            }

            try {
                if ("Livro".equals(tipo)) {
                    biblioteca.cadastrarItem(new Livro(cod, tit, ex1, ex2));
                } else if ("Revista".equals(tipo)) {
                    int edicao = ex1.isBlank() ? 1 : Integer.parseInt(ex1);
                    biblioteca.cadastrarItem(new Revista(cod, tit, edicao));
                } else {
                    int duracao = ex1.isBlank() ? 60 : Integer.parseInt(ex1);
                    biblioteca.cadastrarItem(new DVD(cod, tit, duracao));
                }
                campoCodItem.setText("");
                campoTitulo.setText("");
                campoExtra1.setText("");
                campoExtra2.setText("");
                JOptionPane.showMessageDialog(janela, "Item cadastrado.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(janela, "Edicao ou duracao deve ser um numero inteiro.");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(janela, ex.getMessage());
            }
        });

        btnListItem.addActionListener(e -> {
            areaAcervo.setText("");
            for (ItemAcervo item : biblioteca.listarAcervo()) {
                areaAcervo.append(item.toString() + "\n");
            }
        });

        painelItens.add(formItem, BorderLayout.NORTH);
        painelItens.add(new JScrollPane(areaAcervo), BorderLayout.CENTER);
        painelItens.add(botoesItem, BorderLayout.SOUTH);

        JPanel painelUsuarios = new JPanel(new BorderLayout(6, 6));
        JPanel formUsuario = new JPanel(new GridLayout(3, 2, 6, 6));
        JTextField campoNome = new JTextField();
        JTextField campoMat = new JTextField();
        JComboBox<TipoUsuario> comboPerfil = new JComboBox<>(TipoUsuario.values());

        formUsuario.add(new JLabel("Nome:"));
        formUsuario.add(campoNome);
        formUsuario.add(new JLabel("Matricula:"));
        formUsuario.add(campoMat);
        formUsuario.add(new JLabel("Perfil:"));
        formUsuario.add(comboPerfil);

        JTextArea areaUsuarios = new JTextArea();
        areaUsuarios.setEditable(false);

        JPanel botoesUsuario = new JPanel();
        JButton btnAddUsuario = new JButton("Cadastrar Usuario");
        JButton btnListUsuario = new JButton("Listar Usuarios");
        botoesUsuario.add(btnAddUsuario);
        botoesUsuario.add(btnListUsuario);

        btnAddUsuario.addActionListener(e -> {
            String nome = campoNome.getText().trim();
            String mat = campoMat.getText().trim();
            TipoUsuario perfil = (TipoUsuario) comboPerfil.getSelectedItem();

            if (nome.isBlank() || mat.isBlank()) {
                JOptionPane.showMessageDialog(janela, "Informe nome e matricula.");
                return;
            }

            try {
                Usuario u = new Usuario(nome, mat, perfil);
                biblioteca.cadastrarUsuario(u);
                campoNome.setText("");
                campoMat.setText("");
                JOptionPane.showMessageDialog(janela, "Usuario cadastrado.");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(janela, ex.getMessage());
            }
        });

        btnListUsuario.addActionListener(e -> {
            areaUsuarios.setText("");
            for (Usuario u : biblioteca.listarUsuarios()) {
                areaUsuarios.append(u.toString() + "\n");
            }
        });

        painelUsuarios.add(formUsuario, BorderLayout.NORTH);
        painelUsuarios.add(new JScrollPane(areaUsuarios), BorderLayout.CENTER);
        painelUsuarios.add(botoesUsuario, BorderLayout.SOUTH);

        JPanel painelEmp = new JPanel(new BorderLayout(6, 6));
        JPanel formEmp = new JPanel(new GridLayout(2, 2, 6, 6));
        JTextField campoMatEmp = new JTextField();
        JTextField campoCodEmp = new JTextField();

        formEmp.add(new JLabel("Matricula do Usuario:"));
        formEmp.add(campoMatEmp);
        formEmp.add(new JLabel("Codigo do Item:"));
        formEmp.add(campoCodEmp);

        JTextArea areaEmp = new JTextArea();
        areaEmp.setEditable(false);

        JPanel botoesEmp = new JPanel();
        JButton btnEmprestar = new JButton("Emprestar");
        JButton btnDevolver = new JButton("Devolver");
        JButton btnListarEmp = new JButton("Listar Ativos");
        botoesEmp.add(btnEmprestar);
        botoesEmp.add(btnDevolver);
        botoesEmp.add(btnListarEmp);

        btnEmprestar.addActionListener(e -> {
            try {
                Emprestimo emp = biblioteca.emprestar(campoMatEmp.getText().trim(), campoCodEmp.getText().trim());
                JOptionPane.showMessageDialog(janela, "Emprestimo ok. Prevista: " + emp.getDataPrevista());
                campoMatEmp.setText("");
                campoCodEmp.setText("");
            } catch (NaoEncontradoException | ItemIndisponivelException | LimiteDeEmprestimosException ex) {
                JOptionPane.showMessageDialog(janela, ex.getMessage());
            }
        });

        btnDevolver.addActionListener(e -> {
            try {
                biblioteca.devolver(campoCodEmp.getText().trim());
                JOptionPane.showMessageDialog(janela, "Item devolvido.");
                campoCodEmp.setText("");
            } catch (NaoEncontradoException ex) {
                JOptionPane.showMessageDialog(janela, ex.getMessage());
            }
        });

        btnListarEmp.addActionListener(e -> {
            areaEmp.setText("");
            for (Emprestimo emp : biblioteca.listarEmprestimosAtivos()) {
                areaEmp.append(emp.toString() + "\n");
            }
        });

        painelEmp.add(formEmp, BorderLayout.NORTH);
        painelEmp.add(new JScrollPane(areaEmp), BorderLayout.CENTER);
        painelEmp.add(botoesEmp, BorderLayout.SOUTH);

        abas.addTab("Acervo", painelItens);
        abas.addTab("Usuarios", painelUsuarios);
        abas.addTab("Emprestimos", painelEmp);

        janela.add(abas);
        janela.setVisible(true);
    }
}