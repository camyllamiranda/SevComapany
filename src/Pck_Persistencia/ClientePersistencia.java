package Pck_Persistencia;

import Pck_DAO.ConexaoMySql;
import Pck_Model.ClienteModel;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClientePersistencia {

    public void inserir(ClienteModel cliente) throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_INSERIR_CLIENTE(?, ?, ?, ?, ?)}")) {

            chamadaProcedure.setString(1, cliente.getNome());
            chamadaProcedure.setString(2, cliente.getTelefone());
            chamadaProcedure.setString(3, cliente.getCpf());
            chamadaProcedure.setString(4, cliente.getCidade());
            chamadaProcedure.setString(5, cliente.getEstado());
            chamadaProcedure.executeUpdate();
        }
    }

    public ArrayList<ClienteModel> consultar() throws SQLException {
        ArrayList<ClienteModel> clientes = new ArrayList<>();

        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_CONSULTAR_CLIENTES()}");
             ResultSet resultado = chamadaProcedure.executeQuery()) {

            while (resultado.next()) {
                ClienteModel cliente = new ClienteModel();
                cliente.setCodigo(resultado.getInt("id_cliente"));
                cliente.setNome(resultado.getString("nome"));
                cliente.setTelefone(resultado.getString("telefone"));
                cliente.setCpf(resultado.getString("cpf"));
                cliente.setCidade(resultado.getString("cidade"));
                cliente.setEstado(resultado.getString("estado"));
                clientes.add(cliente);
            }
        }

        return clientes;
    }

    public void alterar(ClienteModel cliente) throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_ALTERAR_CLIENTE(?, ?, ?, ?, ?, ?)}")) {

            chamadaProcedure.setInt(1, cliente.getCodigo());
            chamadaProcedure.setString(2, cliente.getNome());
            chamadaProcedure.setString(3, cliente.getTelefone());
            chamadaProcedure.setString(4, cliente.getCpf());
            chamadaProcedure.setString(5, cliente.getCidade());
            chamadaProcedure.setString(6, cliente.getEstado());
            chamadaProcedure.executeUpdate();
        }
    }

    public void remover(int codigoCliente) throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             CallableStatement chamadaProcedure = conexao.prepareCall(
                     "{CALL PROC_REMOVER_CLIENTE(?)}")) {

            chamadaProcedure.setInt(1, codigoCliente);
            chamadaProcedure.executeUpdate();
        }
    }

    public int consultarTotal() throws SQLException {
        try (Connection conexao = ConexaoMySql.conectar();
             PreparedStatement chamadaFuncao = conexao.prepareStatement(
                     "SELECT FN_TOTAL_CLIENTES() AS total");
             ResultSet resultado = chamadaFuncao.executeQuery()) {

            return resultado.next() ? resultado.getInt("total") : 0;
        }
    }
}