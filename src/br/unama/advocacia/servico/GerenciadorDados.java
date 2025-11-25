package br.unama.advocacia.servico;

// traz as classes cliente e processo da pasta modelo para podermos usar aqui
import br.unama.advocacia.modelo.Cliente;
import br.unama.advocacia.modelo.Processo;
// traz a ferramenta arraylist do proprio java para criar as listas
import java.util.ArrayList;

public class GerenciadorDados {

    // static significa que a lista e compartilhada por todo o programa
    
    // lista para guardar os clientes na memoria
    public static ArrayList<Cliente> listaDeClientes = new ArrayList<>();
    
    // lista para guardar os processos na memoria
    public static ArrayList<Processo> listaDeProcessos = new ArrayList<>();
}