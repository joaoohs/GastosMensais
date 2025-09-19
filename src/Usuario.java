package model;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nome;
    private List<String> descricaoGasto;
    private List<Double> valorGasto;
    private List<String> categoriaGasto;

    public Usuario(String nome) {
        this.nome = nome;
        this.descricaoGasto = new ArrayList<>();
        this.valorGasto = new ArrayList<>();
        this.categoriaGasto = new ArrayList<>();
    }

    public String getNome() { return nome; }

    public void adicionarGasto(String descricao, double valor, String categoria) {
        descricaoGasto.add(descricao);
        valorGasto.add(valor);
        categoriaGasto.add(categoria);
    }

    public List<String> getDescricaoGasto() { return descricaoGasto; }
    public List<Double> getValorGasto() { return valorGasto; }
    public List<String> getCategoriaGasto() { return categoriaGasto; }
}