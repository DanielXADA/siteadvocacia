package br.unama.advocacia.view;

// imports necessarios
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import br.unama.advocacia.modelo.Advogado; // import do advogado

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaPrincipal extends JFrame {

    private JPanel painel;
    private JLabel lblTitulo;
    private JButton btnCadastrarCliente;
    private JButton btnCadastrarProcesso;
    private JButton btnSair;
    
    // vamos guardar o advogado que logou
    private Advogado advogadoLogado; 

    // construtor agora recebe o advogado
    public TelaPrincipal(Advogado advogado) {
        this.advogadoLogado = advogado; // guarda o advogado
        
        setTitle("Menu Principal");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        painel = new JPanel();
        painel.setLayout(null);
        add(painel);

        lblTitulo = new JLabel("Controle de Processos");
        lblTitulo.setFont(new Font("arial", Font.BOLD, 20));
        lblTitulo.setBounds(130, 40, 300, 30);
        painel.add(lblTitulo);

        btnCadastrarCliente = new JButton("Cadastrar Novo Cliente");
        btnCadastrarCliente.setBounds(100, 120, 300, 40);
        painel.add(btnCadastrarCliente);

        btnCadastrarProcesso = new JButton("Cadastrar Novo Processo");
        btnCadastrarProcesso.setBounds(100, 180, 300, 40);
        painel.add(btnCadastrarProcesso);

        btnSair = new JButton("Sair do Sistema");
        btnSair.setBounds(100, 240, 300, 40);
        painel.add(btnSair);

        // logica do botao cadastrar cliente
        btnCadastrarCliente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaCadastroCliente telaCliente = new TelaCadastroCliente();
                telaCliente.setVisible(true);
            }
        });

        // logica do botao cadastrar processo
        btnCadastrarProcesso.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // abre a tela de processo e passa o advogado
                TelaCadastroProcesso telaProcesso = new TelaCadastroProcesso(advogadoLogado);
                telaProcesso.setVisible(true);
            }
        });

        // logica do botao sair
        btnSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }
}