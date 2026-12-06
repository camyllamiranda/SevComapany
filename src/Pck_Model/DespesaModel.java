package Pck_Model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class DespesaModel {

    private int codigo;
    private String descricao;
    private String categoria;
    private LocalDate dataDespesa;
    private BigDecimal valor;

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("Descrição obrigatória");
        }
        this.descricao = descricao.trim();
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public LocalDate getDataDespesa() {
        return dataDespesa;
    }

    public void setDataDespesa(LocalDate dataDespesa) {
        if (dataDespesa == null) {
            throw new IllegalArgumentException("Data da despesa obrigatória");
        }
        this.dataDespesa = dataDespesa;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor da despesa deve ser maior que zero");
        }
        this.valor = valor;
    }
}
