package Pck_Control;

import Pck_Model.ClienteModel;
import Pck_Persistencia.ClientePersistencia;

import java.sql.SQLException;
import java.util.ArrayList;

public class ClienteControl {

    private final ClientePersistencia clientePersistencia = new ClientePersistencia();

    public void inserir(String nome, String telefone, String cpf,
                        String cidade, String estado) throws SQLException {
        ClienteModel cliente = montarCliente(nome, telefone, cpf, cidade, estado);
        clientePersistencia.inserir(cliente);
    }

    public ArrayList<ClienteModel> consultar() throws SQLException {
        return clientePersistencia.consultar();
    }

    public void alterar(int codigoCliente, String nome, String telefone, String cpf,
                        String cidade, String estado) throws SQLException {
        ClienteModel cliente = montarCliente(nome, telefone, cpf, cidade, estado);
        cliente.setCodigo(codigoCliente);
        clientePersistencia.alterar(cliente);
    }

    public void remover(int codigoCliente) throws SQLException {
        clientePersistencia.remover(codigoCliente);
    }

    public int consultarTotal() throws SQLException {
        return clientePersistencia.consultarTotal();
    }

    private ClienteModel montarCliente(String nome, String telefone, String cpf,
                                       String cidade, String estado) {
        ClienteModel cliente = new ClienteModel();
        cliente.setNome(nome);
        cliente.setTelefone(telefone);
        cliente.setCpf(cpf);
        cliente.setCidade(cidade);
        cliente.setEstado(estado);
        return cliente;
    }
}
