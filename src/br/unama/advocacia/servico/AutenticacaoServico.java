package br.unama.advocacia.servico;

import br.unama.advocacia.modelo.Advogado;

// classe responsavel pela logica de login e seguranca
public class AutenticacaoServico {
    
    // simulacao de um usuario padrao ja que nao temos banco de dados
    private Advogado advogadoPadrao;

    public AutenticacaoServico() {
        // cria o advogado admin daniel automaticamente
        this.advogadoPadrao = new Advogado(
            "Dr. Daniel", 
            "111.222.333-44", 
            "91-98888-7777", 
            "OAB/PA 12345", 
            "admin",
            "123" 
        );
    }

    /**
     * aqui realiza o login do advogado
     * @param loginDigitado o login vindo da tela
     * @param senhaDigitada a senha vinda da tela
     * @return é o objeto advogado se o login for bem sucedido, ou null se der errado
     */
    
    // metodo principal que valida a entrada do usuario
    public Advogado fazerLogin(String loginDigitado, String senhaDigitada) {
        // chama o metodo autenticar da classe advogado
        if (advogadoPadrao.autenticar(loginDigitado, senhaDigitada)) {
            System.out.println("Login realizado com sucesso! Bem-vindo, " + advogadoPadrao.getNome());
            // se der certo retorna o objeto para liberar o sistema
            return advogadoPadrao;
        } else {
            System.out.println("Erro: Login ou senha incorretos.");
            // se der errado retorna nulo e bloqueia o acesso
            return null;
        }
    }
}