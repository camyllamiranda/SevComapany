package Pck_Control;

import Pck_Model.VendaModel;
import Pck_Persistencia.VendaPersistencia;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class VendaControl {

    private final VendaPersistencia vendaPersistencia = new VendaPersistencia();

    public void inserir(int codigoCliente, int codigoPeca, LocalDate dataVenda,
                        BigDecimal valorVenda, String formaPagamento) throws SQLException {
        VendaModel venda = montarVenda(codigoCliente, codigoPeca, dataVenda,
                valorVenda, formaPagamento);
        vendaPersistencia.inserir(venda);
    }

    public ArrayList<VendaModel> consultar() throws SQLException {
        return vendaPersistencia.consultar();
    }

    public void alterar(int codigoVenda, int codigoCliente, int codigoPeca,
                        LocalDate dataVenda, BigDecimal valorVenda,
                        String formaPagamento) throws SQLException {
        VendaModel venda = montarVenda(codigoCliente, codigoPeca, dataVenda,
                valorVenda, formaPagamento);
        venda.setCodigo(codigoVenda);
        vendaPersistencia.alterar(venda);
    }

    public void remover(int codigoVenda) throws SQLException {
        vendaPersistencia.remover(codigoVenda);
    }

    public int consultarTotal() throws SQLException {
        return vendaPersistencia.consultarTotal();
    }

    private VendaModel montarVenda(int codigoCliente, int codigoPeca, LocalDate dataVenda,
                                   BigDecimal valorVenda, String formaPagamento) {
        VendaModel venda = new VendaModel();
        venda.setCodigoCliente(codigoCliente);
        venda.setCodigoPeca(codigoPeca);
        venda.setDataVenda(dataVenda);
        venda.setValorVenda(valorVenda);
        venda.setFormaPagamento(formaPagamento);
        return venda;
    }
}
