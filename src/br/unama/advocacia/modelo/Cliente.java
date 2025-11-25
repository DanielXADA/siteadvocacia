package br.unama.advocacia.modelo;

// extends pessoa define a herança
// cliente agora tem nome, cpf e telefone
public class Cliente extends Pessoa {

    // atributos especificos do cliente
    private String email;
    private String endereco;

    // construtor
    // recebe os dados do cliente e tambem os dados da classe mae pessoa
    public Cliente(String nome, String cpf, String telefone, String email, String endereco) {
        
        // super chama o construtor da classe pessoa
        // isso é obrigatório para iniciar os atributos herdados
        super(nome, cpf, telefone);
        
        // this inicia os atributos desta classe
        this.email = email;
        this.endereco = endereco;
    }

    // getters e setters para os atributos especificos

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    // override é um exemplo de polimorfismo
    // ele substitui o metodo que foi herdado da classe mae
    @Override
    public void exibirDados() {
        super.exibirDados(); // chama o metodo original da classe pessoa
        // e agora adiciona os dados especificos do cliente
        System.out.println("email: " + this.email);
        System.out.println("endereco: " + this.endereco);
    }

    @Override
    public String toString() {
        return this.getNome();
    }
}