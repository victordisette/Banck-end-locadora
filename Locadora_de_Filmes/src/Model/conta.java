package Model;

import java.util.ArrayList;
import java.util.List;

public class conta {

   
    private cliente cliente; 
    private int numero;
    private double saldoDevedor;
    
   
    private List<locacao> historicoLocacao;


    public conta(cliente cliente, int numero) {
        this.cliente = cliente;
        this.numero = numero;
        this.saldoDevedor = 0.0;
        this.historicoLocacao = new ArrayList<>();
    }

 
    public void locarFilmes(filme[] filmes) {
        if (filmes == null || filmes.length == 0) {
            System.out.println("Nenhum filme selecionado para locação.");
            return;
        }

        locacao novaLocacao = new locacao(); 
        for (filme filme : filmes) { 
            novaLocacao.addFilme(filme);
        }

        this.historicoLocacao.add(novaLocacao);
        this.saldoDevedor += novaLocacao.getValorTotalAPagar();
    }
    
    public String extratoHistorico() {
        StringBuilder extrato = new StringBuilder();
        
        extrato.append("..:: Histórico de Locações de ").append(this.cliente.getNome()).append(" ::..\n");
        extrato.append("Data da locação\t\t\tLista de filmes\t\tValor da locação\n\n");

        for (locacao locacao : this.historicoLocacao) { // AJUSTE
            extrato.append(locacao.getDataFormatada()).append("\t");
            
            List<String> nomesDosFilmes = new ArrayList<>();
            for(filme filme : locacao.getListaFilmes()) { 
                nomesDosFilmes.add(filme.getTitulo());
            }
            extrato.append(String.join(", ", nomesDosFilmes)).append("\t\t");
            extrato.append(String.format("%.2f", locacao.getValorTotalAPagar())).append("\n");
        }
        
        extrato.append("\nSALDO DEVEDOR TOTAL: R$ ").append(String.format("%.2f", this.saldoDevedor)).append("\n");

        return extrato.toString();
    }

    public void pagarDebito(double valor) {
        if (valor > 0) {
            this.saldoDevedor -= valor;
        }
    }
    
    // Getters e Setters
    public cliente getCliente() { // AJUSTE
        return cliente;
    }

    public void setCliente(cliente cliente) { // AJUSTE
        this.cliente = cliente;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getSaldoDevedor() {
        return saldoDevedor;
    }

    public void setSaldoDevedor(double saldoDevedor) {
        this.saldoDevedor = saldoDevedor;
    }

    public List<locacao> getHistoricoLocacao() { // AJUSTE
        return historicoLocacao;
    }

    public void setHistoricoLocacao(List<locacao> historicoLocacao) { // AJUSTE
        this.historicoLocacao = historicoLocacao;
    }
}