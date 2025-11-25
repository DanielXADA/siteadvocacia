package br.unama.advocacia.modelo;

// esta classe agora é abstrata
// isso significa que ela nao pode ser criada diretamente
// ela serve apenas como modelo para suas classes filhas
public abstract class Processo {

    // atributos normais do processo
    private String numeroProcesso;
    private String descricao;
    private String status;

    // atributos de agregação (importantes)
    private Cliente cliente;
    private Advogado advogadoResponsavel;

    // construtor (continua igual)
    public Processo(String numeroProcesso, String descricao, String status, Cliente cliente, Advogado advogadoResponsavel) {
        this.numeroProcesso = numeroProcesso;
        this.descricao = descricao;
        this.status = status;
        this.cliente = cliente;
        this.advogadoResponsavel = advogadoResponsavel;
    }

    // metodo abstrato para polimorfismo
    // um metodo abstrato nao tem corpo (nao tem {})
    // todas as classes filhas (processocivil, processotrabalhista)
    // sao obrigadas a implementar este metodo
    // cada uma vai calcular de um jeito diferente
    public abstract double calcularCustas();

    // getters e setters (continuam iguais)

    public String getNumeroProcesso() {
        return numeroProcesso;
    }

    public void setNumeroProcesso(String numeroProcesso) {
        this.numeroProcesso = numeroProcesso;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Advogado getAdvogadoResponsavel() {
        return advogadoResponsavel;
    }

    public void setAdvogadoResponsavel(Advogado advogadoResponsavel) {
        this.advogadoResponsavel = advogadoResponsavel;
    }

    // metodo de exibir dados (continua igual)
    public void exibirDadosCompletos() {
        System.out.println("processo numero: " + this.numeroProcesso);
        System.out.println("descricao: " + this.descricao);
        System.out.println("status: " + this.status);
        System.out.println("advogado responsavel: " + this.advogadoResponsavel.getNome());
        System.out.println("cliente: " + this.cliente.getNome() + " (cpf: " + this.cliente.getCpf() + ")");
    }
}