package Pck_Control;

import Pck_Model.PecaModel;
import Pck_Persistencia.PecaPersistencia;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class PecaControl {

    private final PecaPersistencia pecaPersistencia = new PecaPersistencia();

    public void inserir(String nome, String marca, String categoria, String tamanho,
                        String cor, String condicao, LocalDate dataCompra,
                        BigDecimal valorEuro, BigDecimal cotacaoEuro,
                        String situacao) throws SQLException {
        PecaModel peca = montarPeca(nome, marca, categoria, tamanho, cor, condicao,
                dataCompra, valorEuro, cotacaoEuro, situacao);
        pecaPersistencia.inserir(peca);
    }

    public ArrayList<PecaModel> consultar() throws SQLException {
        return pecaPersistencia.consultar();
    }

    public void alterar(int codigoPeca, String nome, String marca, String categoria,
                        String tamanho, String cor, String condicao,
                        LocalDate dataCompra, BigDecimal valorEuro,
                        BigDecimal cotacaoEuro, String situacao) throws SQLException {
        PecaModel peca = montarPeca(nome, marca, categoria, tamanho, cor, condicao,
                dataCompra, valorEuro, cotacaoEuro, situacao);
        peca.setCodigo(codigoPeca);
        pecaPersistencia.alterar(peca);
    }

    public void remover(int codigoPeca) throws SQLException {
        pecaPersistencia.remover(codigoPeca);
    }

    public int consultarTotal() throws SQLException {
        return pecaPersistencia.consultarTotal();
    }

    private PecaModel montarPeca(String nome, String marca, String categoria,
                                 String tamanho, String cor, String condicao,
                                 LocalDate dataCompra, BigDecimal valorEuro,
                                 BigDecimal cotacaoEuro, String situacao) {
        PecaModel peca = new PecaModel();
        peca.setNome(nome);
        peca.setMarca(marca);
        peca.setCategoria(categoria);
        peca.setTamanho(tamanho);
        peca.setCor(cor);
        peca.setCondicao(condicao);
        peca.setDataCompra(dataCompra);
        peca.setValorEuro(valorEuro);
        peca.setCotacaoEuro(cotacaoEuro);
        peca.setSituacao(situacao);
        return peca;
    }
}
