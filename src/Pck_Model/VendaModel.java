package Pck_Model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class VendaModel {

    private int codigo;
    private int codigoCliente;
    private String nomeCliente;
    private int codigoPeca;
    private String descricaoPeca;
    private LocalDate dataVenda;
    private BigDecimal valorVenda;
    private String formaPagamento;

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigoCliente() {
        return codigoCliente;
    }

    public void setCodigoCliente(int codigoCliente) {
        if (codigoCliente <= 0) {
            throw new IllegalArgumentException("Selecione um cliente");
        }
        this.codigoCliente = codigoCliente;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public int getCodigoPeca() {
        return codigoPeca;
    }

    public void setCodigoPeca(int codigoPeca) {
        if (codigoPeca <= 0) {
            throw new IllegalArgumentException("Selecione uma peça");
        }
        this.codigoPeca = codigoPeca;
    }

    public String getDescricaoPeca() {
        return descricaoPeca;
    }

    public void setDescricaoPeca(String descricaoPeca) {
        this.descricaoPeca = descricaoPeca;
    }

    public LocalDate getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDate dataVenda) {
        if (dataVenda == null) {
            throw new IllegalArgumentException("Data da venda obrigatória");
        }
        this.dataVenda = dataVenda;
    }

    public BigDecimal getValorVenda() {
        return valorVenda;
    }

    public void setValorVenda(BigDecimal valorVenda) {
        if (valorVenda == null || valorVenda.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor da venda deve ser maior que zero");
        }
        this.valorVenda = valorVenda;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }
}
