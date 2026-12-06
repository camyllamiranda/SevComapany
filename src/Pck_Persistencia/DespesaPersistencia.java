package Pck_Persistencia;

import Pck_DAO.ConexaoMySql;
import Pck_Model.DespesaModel;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class DespesaPersistencia {

    public void inserir(DespesaModel despesa) throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_INSERIR_DESPESA(?, ?, ?, ?)}")) {

            chamadaProcedure.setString(1, despesa.getDescricao());
            chamadaProcedure.setString(2, despesa.getCategoria());
            chamadaProcedure.setObject(3, despesa.getDataDespesa());
            chamadaProcedure.setBigDecimal(4, despesa.getValor());
            chamadaProcedure.executeUpdate();
        }
    }

    public ArrayList<DespesaModel> consultar() throws SQLException {
        ArrayList<DespesaModel> despesas = new ArrayList<>();

        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_CONSULTAR_DESPESAS()}");
             ResultSet resultado = chamadaProcedure.executeQuery()) {

            while (resultado.next()) {
                DespesaModel despesa = new DespesaModel();
                despesa.setCodigo(resultado.getInt("id_despesa"));
                despesa.setDescricao(resultado.getString("descricao"));
                despesa.setCategoria(resultado.getString("categoria"));
                despesa.setDataDespesa(resultado.getObject("data_despesa", LocalDate.class));
                despesa.setValor(resultado.getBigDecimal("valor"));
                despesas.add(despesa);
            }
        }

        return despesas;
    }

    public void alterar(DespesaModel despesa) throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_ALTERAR_DESPESA(?, ?, ?, ?, ?)}")) {

            chamadaProcedure.setInt(1, despesa.getCodigo());
            chamadaProcedure.setString(2, despesa.getDescricao());
            chamadaProcedure.setString(3, despesa.getCategoria());
            chamadaProcedure.setObject(4, despesa.getDataDespesa());
            chamadaProcedure.setBigDecimal(5, despesa.getValor());
            chamadaProcedure.executeUpdate();
        }
    }

    public void remover(int codigoDespesa) throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_REMOVER_DESPESA(?)}")) {

            chamadaProcedure.setInt(1, codigoDespesa);
            chamadaProcedure.executeUpdate();
        }
    }

    public int consultarTotal() throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             PreparedStatement chamadaFuncao = conexao.prepareStatement(
                     "SELECT FN_TOTAL_DESPESAS() AS total");
             ResultSet resultado = chamadaFuncao.executeQuery()) {

            return resultado.next() ? resultado.getInt("total") : 0;
        }
    }
}