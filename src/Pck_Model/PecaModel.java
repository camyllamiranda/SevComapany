package Pck_Model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PecaModel {

    private int codigo;
    private String nome;
    private String marca;
    private String categoria;
    private String tamanho;
    private String cor;
    private String condicao;
    private LocalDate dataCompra;
    private BigDecimal valorEuro;
    private BigDecimal cotacaoEuro;
    private BigDecimal custoReal;
    private String situacao;

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da peça obrigatório");
        }
        this.nome = nome.trim();
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("Marca obrigatória");
        }
        this.marca = marca.trim();
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        if (tamanho == null || tamanho.trim().isEmpty()) {
            throw new IllegalArgumentException("Tamanho obrigatório");
        }
        this.tamanho = tamanho.trim();
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        if (cor == null || cor.trim().isEmpty()) {
            throw new IllegalArgumentException("Cor obrigatória");
        }
        this.cor = cor.trim();
    }

    public String getCondicao() {
        return condicao;
    }

    public void setCondicao(String condicao) {
        this.condicao = condicao;
    }

    public LocalDate getDataCompra() {
        return dataCompra;
    }

    public void setDataCompra(LocalDate dataCompra) {
        if (dataCompra == null) {
            throw new IllegalArgumentException("Data da compra obrigatória");
        }
        this.dataCompra = dataCompra;
    }

    public BigDecimal getValorEuro() {
        return valorEuro;
    }

    public void setValorEuro(BigDecimal valorEuro) {
        if (valorEuro == null || valorEuro.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor em euro deve ser maior que zero");
        }
        this.valorEuro = valorEuro;
    }

    public BigDecimal getCotacaoEuro() {
        return cotacaoEuro;
    }

    public void setCotacaoEuro(BigDecimal cotacaoEuro) {
        if (cotacaoEuro == null || cotacaoEuro.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Cotação do euro deve ser maior que zero");
        }
        this.cotacaoEuro = cotacaoEuro;
    }

    public BigDecimal getCustoReal() {
        return custoReal;
    }

    public void setCustoReal(BigDecimal custoReal) {
        this.custoReal = custoReal;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    @Override
    public String toString() {
        return codigo + " - " + nome + " " + marca + " - " + situacao;
    }
}
