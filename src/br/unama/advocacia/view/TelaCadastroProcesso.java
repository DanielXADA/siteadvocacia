package br.unama.advocacia.view;

// imports necessarios
import javax.swing.JButton;
import javax.swing.JComboBox;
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

import br.unama.advocacia.modelo.Advogado;
import br.unama.advocacia.modelo.Cliente;
import br.unama.advocacia.modelo.Processo;
import br.unama.advocacia.modelo.ProcessoCivil;
import br.unama.advocacia.modelo.ProcessoTrabalhista;
import br.unama.advocacia.servico.GerenciadorDados;

// tela de cadastro de processo com placeholders
public class TelaCadastroProcesso extends JFrame {

    private JPanel painel;
    private JLabel lblTitulo, lblNumero, lblDescricao, lblStatus, lblTipo, lblCliente;
    private JTextField txtNumero, txtDescricao, txtStatus;
    private JComboBox<String> comboTipo; 
    private JComboBox<Cliente> comboCliente; 
    private JButton btnSalvar;
    private Advogado advogadoResponsavel; 

    public TelaCadastroProcesso(Advogado advogado) {
        this.advogadoResponsavel = advogado; 

        setTitle("Cadastro de Novo Processo");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        painel = new JPanel();
        painel.setLayout(null);
        add(painel);

        lblTitulo = new JLabel("Dados do Novo Processo");
        lblTitulo.setBounds(150, 20, 200, 25);
        painel.add(lblTitulo);

        // campo numero com placeholder
        lblNumero = new JLabel("Número:");
        lblNumero.setBounds(50, 80, 80, 25);
        painel.add(lblNumero);
        txtNumero = new JTextField();
        txtNumero.setBounds(140, 80, 250, 25);
        adicionarPlaceholder(txtNumero, "ex: 0012345");
        painel.add(txtNumero);

        // campo descricao com placeholder
        lblDescricao = new JLabel("Descrição:");
        lblDescricao.setBounds(50, 120, 80, 25);
        painel.add(lblDescricao);
        txtDescricao = new JTextField();
        txtDescricao.setBounds(140, 120, 250, 25);
        adicionarPlaceholder(txtDescricao, "ex: acao de danos morais");
        painel.add(txtDescricao);

        // campo status
        lblStatus = new JLabel("Status:");
        lblStatus.setBounds(50, 160, 80, 25);
        painel.add(lblStatus);
        txtStatus = new JTextField("em andamento");
        txtStatus.setBounds(140, 160, 250, 25);
        painel.add(txtStatus);

        // campo tipo
        lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(50, 200, 80, 25);
        painel.add(lblTipo);
        String[] tipos = {"Processo Civil", "Processo Trabalhista"};
        comboTipo = new JComboBox<>(tipos);
        comboTipo.setBounds(140, 200, 250, 25);
        painel.add(comboTipo);

        // campo cliente
        lblCliente = new JLabel("Cliente:");
        lblCliente.setBounds(50, 240, 80, 25);
        painel.add(lblCliente);
        comboCliente = new JComboBox<>();
        comboCliente.setBounds(140, 240, 250, 25);
        painel.add(comboCliente);
        
        carregarClientesNaComboBox();

        btnSalvar = new JButton("Salvar Processo");
        btnSalvar.setBounds(140, 350, 200, 30);
        painel.add(btnSalvar);

        btnSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salvarProcesso();
            }
        });
    }

    // carrega os clientes na lista
    private void carregarClientesNaComboBox() {
        comboCliente.removeAllItems(); 
        for (Cliente c : GerenciadorDados.listaDeClientes) {
            comboCliente.addItem(c);
        }
    }

    // salva o processo com validacao dos placeholders
    private void salvarProcesso() {
        String numero = txtNumero.getText();
        String descricao = txtDescricao.getText();
        String status = txtStatus.getText();
        
        // validacao para nao salvar se estiver vazio ou com o texto do placeholder
        if (numero.isEmpty() || numero.equals("ex: 0012345") || 
            descricao.isEmpty() || descricao.equals("ex: acao de danos morais")) {
            
            JOptionPane.showMessageDialog(null, "erro: preencha numero e descricao corretamente", "campos invalidos", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // verifica se tem cliente selecionado
        Cliente clienteSelecionado = (Cliente) comboCliente.getSelectedItem();
        if (clienteSelecionado == null) {
            JOptionPane.showMessageDialog(null, "erro: selecione um cliente primeiro", "erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String tipoSelecionado = (String) comboTipo.getSelectedItem();
        Processo novoProcesso; 
        
        // calcula o preco baseado no tipo escolhido
        if (tipoSelecionado.equals("Processo Civil")) {
            novoProcesso = new ProcessoCivil(numero, descricao, status, clienteSelecionado, advogadoResponsavel);
        } else {
            novoProcesso = new ProcessoTrabalhista(numero, descricao, status, clienteSelecionado, advogadoResponsavel);
        }
        
        // salva na lista
        GerenciadorDados.listaDeProcessos.add(novoProcesso);
        
        // mostra mensagem de sucesso
        JOptionPane.showMessageDialog(null, "processo salvo com sucesso\ntipo: " + tipoSelecionado + "\ncustas: r$ " + novoProcesso.calcularCustas());
        dispose();
    }

    // metodo auxiliar para criar o placeholder nos campos
    private void adicionarPlaceholder(JTextField campo, String textoPlaceholder) {
        campo.setText(textoPlaceholder);
        campo.setForeground(Color.GRAY);

        campo.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (campo.getText().equals(textoPlaceholder)) {
                    campo.setText("");
                    campo.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (campo.getText().isEmpty()) {
                    campo.setText(textoPlaceholder);
                    campo.setForeground(Color.GRAY);
                }
            }
        });
    }
}