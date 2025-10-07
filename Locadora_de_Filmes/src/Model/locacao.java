package Model;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class locacao {

    private Date data;
    private double valorTotalAPagar;
    private List<filme> listaFilmes;

    public locacao() {
        this.data = new Date();
        this.listaFilmes = new ArrayList<>();
        this.valorTotalAPagar = 0;
    }

    public void addFilme(filme filme) {
        if (filme != null) {
            this.listaFilmes.add(filme);
            this.valorTotalAPagar += filme.getValorLocacao();
        }
    }

    public String getDataFormatada() {
        SimpleDateFormat sdf = new SimpleDateFormat("E MMM dd HH:mm:ss z yyyy");
        return sdf.format(this.data);
    }

    // GETTERS E SETTERS
    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }
    public double getValorTotalAPagar() { return valorTotalAPagar; }
    public List<filme> getListaFilmes() { return listaFilmes; }
}