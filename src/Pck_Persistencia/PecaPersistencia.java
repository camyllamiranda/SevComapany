package Pck_Persistencia;

import Pck_DAO.ConexaoMySql;
import Pck_Model.PecaModel;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class PecaPersistencia {

    public void inserir(PecaModel peca) throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_INSERIR_PECA(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}")) {

            chamadaProcedure.setString(1, peca.getNome());
            chamadaProcedure.setString(2, peca.getMarca());
            chamadaProcedure.setString(3, peca.getCategoria());
            chamadaProcedure.setString(4, peca.getTamanho());
            chamadaProcedure.setString(5, peca.getCor());
            chamadaProcedure.setString(6, peca.getCondicao());
            chamadaProcedure.setObject(7, peca.getDataCompra());
            chamadaProcedure.setBigDecimal(8, peca.getValorEuro());
            chamadaProcedure.setBigDecimal(9, peca.getCotacaoEuro());
            chamadaProcedure.setString(10, peca.getSituacao());
            chamadaProcedure.executeUpdate();
        }
    }

    public ArrayList<PecaModel> consultar() throws SQLException {
        ArrayList<PecaModel> pecas = new ArrayList<>();

        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_CONSULTAR_PECAS()}");
             ResultSet resultado = chamadaProcedure.executeQuery()) {

            while (resultado.next()) {
                PecaModel peca = new PecaModel();
                peca.setCodigo(resultado.getInt("id_peca"));
                peca.setNome(resultado.getString("nome"));
                peca.setMarca(resultado.getString("marca"));
                peca.setCategoria(resultado.getString("categoria"));
                peca.setTamanho(resultado.getString("tamanho"));
                peca.setCor(resultado.getString("cor"));
                peca.setCondicao(resultado.getString("condicao"));
                peca.setDataCompra(resultado.getObject("data_compra", LocalDate.class));
                peca.setValorEuro(resultado.getBigDecimal("valor_euro"));
                peca.setCotacaoEuro(resultado.getBigDecimal("cotacao_euro"));
                peca.setCustoReal(resultado.getBigDecimal("custo_real"));
                peca.setSituacao(resultado.getString("situacao"));
                pecas.add(peca);
            }
        }

        return pecas;
    }

    public void alterar(PecaModel peca) throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_ALTERAR_PECA(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}")) {

            chamadaProcedure.setInt(1, peca.getCodigo());
            chamadaProcedure.setString(2, peca.getNome());
            chamadaProcedure.setString(3, peca.getMarca());
            chamadaProcedure.setString(4, peca.getCategoria());
            chamadaProcedure.setString(5, peca.getTamanho());
            chamadaProcedure.setString(6, peca.getCor());
            chamadaProcedure.setString(7, peca.getCondicao());
            chamadaProcedure.setObject(8, peca.getDataCompra());
            chamadaProcedure.setBigDecimal(9, peca.getValorEuro());
            chamadaProcedure.setBigDecimal(10, peca.getCotacaoEuro());
            chamadaProcedure.setString(11, peca.getSituacao());
            chamadaProcedure.executeUpdate();
        }
    }

    public void remover(int codigoPeca) throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_REMOVER_PECA(?)}")) {

            chamadaProcedure.setInt(1, codigoPeca);
            chamadaProcedure.executeUpdate();
        }
    }

    public int consultarTotal() throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             PreparedStatement chamadaFuncao = conexao.prepareStatement(
                     "SELECT FN_TOTAL_PECAS() AS total");
             ResultSet resultado = chamadaFuncao.executeQuery()) {

            return resultado.next() ? resultado.getInt("total") : 0;
        }
    }
}