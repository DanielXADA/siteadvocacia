package br.unama.advocacia.modelo;

// processocivil 'herda de' processo
public class ProcessoCivil extends Processo {

    // construtor da classe filha
    public ProcessoCivil(String numeroProcesso, String descricao, String status, Cliente cliente, Advogado advogadoResponsavel) {
        // super() chama o construtor da classe mae (processo)
        super(numeroProcesso, descricao, status, cliente, advogadoResponsavel);
    }

    // aqui acontece o polimorfismo
    // @override indica que estamos implementando o metodo abstrato
    // esta é a 'forma' do polimorfismo para o processo civil
    @Override
    public double calcularCustas() {
        // vamos supor que a custa de um processo civil é fixa
        return 1500.00;
    }
    
}