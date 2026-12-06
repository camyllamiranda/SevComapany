package Pck_Control;

import Pck_Model.DespesaModel;
import Pck_Persistencia.DespesaPersistencia;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class DespesaControl {

    private final DespesaPersistencia despesaPersistencia = new DespesaPersistencia();

    public void inserir(String descricao, String categoria, LocalDate dataDespesa,
                        BigDecimal valor) throws SQLException {
        DespesaModel despesa = montarDespesa(descricao, categoria, dataDespesa, valor);
        despesaPersistencia.inserir(despesa);
    }

    public ArrayList<DespesaModel> consultar() throws SQLException {
        return despesaPersistencia.consultar();
    }

    public void alterar(int codigoDespesa, String descricao, String categoria,
                        LocalDate dataDespesa, BigDecimal valor) throws SQLException {
        DespesaModel despesa = montarDespesa(descricao, categoria, dataDespesa, valor);
        despesa.setCodigo(codigoDespesa);
        despesaPersistencia.alterar(despesa);
    }

    public void remover(int codigoDespesa) throws SQLException {
        despesaPersistencia.remover(codigoDespesa);
    }

    public int consultarTotal() throws SQLException {
        return despesaPersistencia.consultarTotal();
    }

    private DespesaModel montarDespesa(String descricao, String categoria,
                                       LocalDate dataDespesa, BigDecimal valor) {
        DespesaModel despesa = new DespesaModel();
        despesa.setDescricao(descricao);
        despesa.setCategoria(categoria);
        despesa.setDataDespesa(dataDespesa);
        despesa.setValor(valor);
        return despesa;
    }
}
