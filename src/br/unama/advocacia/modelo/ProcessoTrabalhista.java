package br.unama.advocacia.modelo;

// processotrabalhista tambem 'herda de' processo
public class ProcessoTrabalhista extends Processo {

    // construtor
    public ProcessoTrabalhista(String numeroProcesso, String descricao, String status, Cliente cliente, Advogado advogadoResponsavel) {
        // aqui chama o construtor da classe mae
        super(numeroProcesso, descricao, status, cliente, advogadoResponsavel);
    }

    // aqui acontece o polimorfismo (de novo)
    // @override implementando o mesmo metodo, mas de forma diferente
    // esta é a 'forma' do polimorfismo para o processo trabalhista
    @Override
    public double calcularCustas() {
        return 3000.00;
    }
    
}