package Pck_Model;

import java.math.BigDecimal;

public class LucroModel {

    private int mes;
    private BigDecimal totalVendido;
    private BigDecimal custoPecasVendidas;
    private BigDecimal totalDespesas;
    private BigDecimal lucro;

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public BigDecimal getTotalVendido() {
        return totalVendido;
    }

    public void setTotalVendido(BigDecimal totalVendido) {
        this.totalVendido = totalVendido;
    }

    public BigDecimal getCustoPecasVendidas() {
        return custoPecasVendidas;
    }

    public void setCustoPecasVendidas(BigDecimal custoPecasVendidas) {
        this.custoPecasVendidas = custoPecasVendidas;
    }

    public BigDecimal getTotalDespesas() {
        return totalDespesas;
    }

    public void setTotalDespesas(BigDecimal totalDespesas) {
        this.totalDespesas = totalDespesas;
    }

    public BigDecimal getLucro() {
        return lucro;
    }

    public void setLucro(BigDecimal lucro) {
        this.lucro = lucro;
    }
}