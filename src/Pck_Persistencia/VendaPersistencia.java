package Pck_Persistencia;

import Pck_DAO.ConexaoMySql;
import Pck_Model.VendaModel;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class VendaPersistencia {

    public void inserir(VendaModel venda) throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_INSERIR_VENDA(?, ?, ?, ?, ?)}")) {

            chamadaProcedure.setInt(1, venda.getCodigoCliente());
            chamadaProcedure.setInt(2, venda.getCodigoPeca());
            chamadaProcedure.setObject(3, venda.getDataVenda());
            chamadaProcedure.setBigDecimal(4, venda.getValorVenda());
            chamadaProcedure.setString(5, venda.getFormaPagamento());
            chamadaProcedure.executeUpdate();
        }
    }

    public ArrayList<VendaModel> consultar() throws SQLException {
        ArrayList<VendaModel> vendas = new ArrayList<>();

        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_CONSULTAR_VENDAS()}");
             ResultSet resultado = chamadaProcedure.executeQuery()) {

            while (resultado.next()) {
                VendaModel venda = new VendaModel();
                venda.setCodigo(resultado.getInt("id_venda"));
                venda.setCodigoCliente(resultado.getInt("id_cliente"));
                venda.setNomeCliente(resultado.getString("nome_cliente"));
                venda.setCodigoPeca(resultado.getInt("id_peca"));
                venda.setDescricaoPeca(resultado.getString("descricao_peca"));
                venda.setDataVenda(resultado.getObject("data_venda", LocalDate.class));
                venda.setValorVenda(resultado.getBigDecimal("valor_venda"));
                venda.setFormaPagamento(resultado.getString("forma_pagamento"));
                vendas.add(venda);
            }
        }

        return vendas;
    }

    public void alterar(VendaModel venda) throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_ALTERAR_VENDA(?, ?, ?, ?, ?, ?)}")) {

            chamadaProcedure.setInt(1, venda.getCodigo());
            chamadaProcedure.setInt(2, venda.getCodigoCliente());
            chamadaProcedure.setInt(3, venda.getCodigoPeca());
            chamadaProcedure.setObject(4, venda.getDataVenda());
            chamadaProcedure.setBigDecimal(5, venda.getValorVenda());
            chamadaProcedure.setString(6, venda.getFormaPagamento());
            chamadaProcedure.executeUpdate();
        }
    }

    public void remover(int codigoVenda) throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_REMOVER_VENDA(?)}")) {

            chamadaProcedure.setInt(1, codigoVenda);
            chamadaProcedure.executeUpdate();
        }
    }

    public int consultarTotal() throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             PreparedStatement chamadaFuncao = conexao.prepareStatement(
                     "SELECT FN_TOTAL_VENDAS() AS total");
             ResultSet resultado = chamadaFuncao.executeQuery()) {

            return resultado.next() ? resultado.getInt("total") : 0;
        }
    }
}