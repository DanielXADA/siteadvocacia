package br.unama.advocacia.view;

// imports importantes para a interface grafica
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

// imports das classes de modelo e serviço
import br.unama.advocacia.modelo.Advogado;
import br.unama.advocacia.servico.AutenticacaoServico;
 
// imports para lidar com o 'clique' do mouse
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaLogin extends JFrame {

    private JLabel lblLogin;
    private JTextField txtLogin;
    private JLabel lblSenha;
    private JPasswordField pwdSenha;
    private JButton btnEntrar;

    private AutenticacaoServico servicoDeLogin;

    // construtor
    public TelaLogin() {
        this.servicoDeLogin = new AutenticacaoServico();

        setTitle("Login Sistema de Advocacia");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        lblLogin = new JLabel("Login:");
        lblLogin.setBounds(50, 40, 80, 25);
        add(lblLogin);

        txtLogin = new JTextField();
        txtLogin.setBounds(130, 40, 180, 25);
        add(txtLogin);

        lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(50, 80, 80, 25);
        add(lblSenha);

        pwdSenha = new JPasswordField();
        pwdSenha.setBounds(130, 80, 180, 25);
        add(pwdSenha);

        btnEntrar = new JButton("Entrar");
        btnEntrar.setBounds(130, 130, 100, 30);
        add(btnEntrar);

        // logica do botao
        btnEntrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String loginDigitado = txtLogin.getText();
                String senhaDigitada = new String(pwdSenha.getPassword());

                Advogado advogadoLogado = servicoDeLogin.fazerLogin(loginDigitado, senhaDigitada);

                if (advogadoLogado != null) {
                    // sucesso
                    JOptionPane.showMessageDialog(null, "bem-vindo, " + advogadoLogado.getNome());
                    
                    // aqui esta a modificacao
                    // criando e exibindo a tela principal
                    // e passando o advogado que logou para ela
                    TelaPrincipal telaMenu = new TelaPrincipal(advogadoLogado); 
                    telaMenu.setVisible(true); 

                    dispose(); // fecha a tela de login
                } else {
                    // falha
                    JOptionPane.showMessageDialog(null, "login ou senha incorretos", "Erro de Login", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    // este é o ponto de partida de todo o programa
    public static void main(String[] args) {
        TelaLogin tela = new TelaLogin();
        tela.setVisible(true);
    }
}