package br.unama.advocacia.modelo;

// extends pessoa define a heranca
public class Advogado extends Pessoa {

    // atributos especificos do advogado
    private String oab;
    private String login;
    private String senha;

    // construtor recebe dados do advogado e da classe mae
    public Advogado(String nome, String cpf, String telefone, String oab, String login, String senha) {
        // super chama o construtor da classe pessoa
        super(nome, cpf, telefone);
        
        this.oab = oab;
        this.login = login;
        this.senha = senha;
    }

    // getters e setters para encapsulamento

    public String getOab() {
        return oab;
    }

    public void setOab(String oab) {
        this.oab = oab;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    // metodo com a logica de login
    public boolean autenticar(String loginDigitado, String senhaDigitada) {
        if (this.login.equals(loginDigitado) && this.senha.equals(senhaDigitada)) {
            return true;
        } else {
            return false;
        }
    }
    
    // polimorfismo sobrescrevendo metodo da classe mae
    @Override
    public void exibirDados() {
        super.exibirDados(); // chama o metodo original
        System.out.println("OAB: " + this.oab);
        System.out.println("Login: " + this.login);
    }
}