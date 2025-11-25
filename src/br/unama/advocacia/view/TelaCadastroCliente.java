package br.unama.advocacia.view;

// imports necessarios
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import br.unama.advocacia.modelo.Cliente;
import br.unama.advocacia.servico.GerenciadorDados;

// tela de cadastro com placeholders para orientar o usuario
public class TelaCadastroCliente extends JFrame {

    // atributos da tela
    private JPanel painel;
    private JLabel lblTitulo, lblNome, lblCpf, lblTelefone, lblEmail, lblEndereco;
    private JTextField txtNome, txtCpf, txtTelefone, txtEmail, txtEndereco;
    private JButton btnSalvar;

    // construtor da tela
    public TelaCadastroCliente() {

        // configuracoes iniciais da janela
        setTitle("cadastro de novo cliente");
        setSize(450, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // painel principal
        painel = new JPanel();
        painel.setLayout(null);
        add(painel);

        // titulo da tela
        lblTitulo = new JLabel("dados do cliente");
        lblTitulo.setBounds(150, 20, 200, 25);
        painel.add(lblTitulo);

        // campo nome com placeholder
        lblNome = new JLabel("nome:*");
        lblNome.setBounds(50, 80, 80, 25);
        painel.add(lblNome);
        txtNome = new JTextField();
        txtNome.setBounds(140, 80, 250, 25);
        adicionarPlaceholder(txtNome, "ex: joao da silva");
        painel.add(txtNome);

        // campo cpf com placeholder
        lblCpf = new JLabel("cpf:*");
        lblCpf.setBounds(50, 120, 80, 25);
        painel.add(lblCpf);
        txtCpf = new JTextField();
        txtCpf.setBounds(140, 120, 250, 25);
        adicionarPlaceholder(txtCpf, "000.000.000-00");
        painel.add(txtCpf);

        // campo telefone com placeholder
        lblTelefone = new JLabel("telefone:");
        lblTelefone.setBounds(50, 160, 80, 25);
        painel.add(lblTelefone);
        txtTelefone = new JTextField();
        txtTelefone.setBounds(140, 160, 250, 25);
        adicionarPlaceholder(txtTelefone, "(91) 98888-0000");
        painel.add(txtTelefone);

        // campo email com placeholder
        lblEmail = new JLabel("email:");
        lblEmail.setBounds(50, 200, 80, 25);
        painel.add(lblEmail);
        txtEmail = new JTextField();
        txtEmail.setBounds(140, 200, 250, 25);
        adicionarPlaceholder(txtEmail, "exemplo@gmail.com");
        painel.add(txtEmail);

        // campo endereco com placeholder
        lblEndereco = new JLabel("endereco:");
        lblEndereco.setBounds(50, 240, 80, 25);
        painel.add(lblEndereco);
        txtEndereco = new JTextField();
        txtEndereco.setBounds(140, 240, 250, 25);
        adicionarPlaceholder(txtEndereco, "rua, bairro, numero");
        painel.add(txtEndereco);

        // botao salvar
        btnSalvar = new JButton("salvar cliente");
        btnSalvar.setBounds(140, 320, 150, 30);
        painel.add(btnSalvar);

        // acao do botao salvar
        btnSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                // pega os dados dos campos
                String nome = txtNome.getText();
                String cpf = txtCpf.getText();
                String telefone = txtTelefone.getText();
                String email = txtEmail.getText();
                String endereco = txtEndereco.getText();

                // validacao para nao salvar vazio ou com o texto do placeholder
                if (nome.isEmpty() || nome.equals("ex: joao da silva") || 
                    cpf.isEmpty() || cpf.equals("000.000.000-00")) {
                    
                    JOptionPane.showMessageDialog(null, "erro: preencha os dados corretamente");
                    return;
                }

                // cria o objeto cliente e salva na lista
                Cliente novoCliente = new Cliente(nome, cpf, telefone, email, endereco);
                GerenciadorDados.listaDeClientes.add(novoCliente);
                
                JOptionPane.showMessageDialog(null, "cliente salvo com sucesso");
                dispose();
            }
        });
    }

    // metodo auxiliar que cria o efeito visual de placeholder nos campos de texto
    private void adicionarPlaceholder(JTextField campo, String textoPlaceholder) {
        // define o texto inicial e a cor cinza para indicar que é um exemplo
        campo.setText(textoPlaceholder);
        campo.setForeground(Color.GRAY);

        // adiciona o ouvinte de foco para limpar ou restaurar o texto
        campo.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                // quando o usuario clica no campo limpa o texto se for o placeholder
                if (campo.getText().equals(textoPlaceholder)) {
                    campo.setText("");
                    campo.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                // quando o usuario sai do campo restaura o placeholder se estiver vazio
                if (campo.getText().isEmpty()) {
                    campo.setText(textoPlaceholder);
                    campo.setForeground(Color.GRAY);
                }
            }
        });
    }
}