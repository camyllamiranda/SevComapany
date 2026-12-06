package Pck_Persistencia;

import Pck_DAO.ConexaoMySql;
import Pck_Model.LucroModel;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class LucroPersistencia {

    public ArrayList<LucroModel> consultarLucroPorMes(int ano) throws SQLException {
        ArrayList<LucroModel> lucrosMensais = new ArrayList<>();

        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_LUCRO_POR_MES(?)}")) {

            chamadaProcedure.setInt(1, ano);

            try (ResultSet resultado = chamadaProcedure.executeQuery()) {
                while (resultado.next()) {
                    LucroModel lucroDoMes = new LucroModel();
                    lucroDoMes.setMes(resultado.getInt("mes"));
                    lucroDoMes.setTotalVendido(resultado.getBigDecimal("total_vendido"));
                    lucroDoMes.setCustoPecasVendidas(resultado.getBigDecimal("custo_pecas"));
                    lucroDoMes.setTotalDespesas(resultado.getBigDecimal("total_despesas"));
                    lucroDoMes.setLucro(resultado.getBigDecimal("lucro"));
                    lucrosMensais.add(lucroDoMes);
                }
            }
        }

        return lucrosMensais;
    }

    public BigDecimal consultarLucroDoAno(int ano) throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             PreparedStatement chamadaFuncao = conexao.prepareStatement(
                     "SELECT FN_LUCRO_DO_ANO(?) AS lucro")) {

            chamadaFuncao.setInt(1, ano);

            try (ResultSet resultado = chamadaFuncao.executeQuery()) {
                return resultado.next() ? resultado.getBigDecimal("lucro") : BigDecimal.ZERO;
            }
        }
    }
}