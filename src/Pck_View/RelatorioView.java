package Pck_View;

import Pck_Control.ClienteControl;
import Pck_Control.DespesaControl;
import Pck_Control.LucroControl;
import Pck_Control.PecaControl;
import Pck_Control.VendaControl;
import Pck_Model.ClienteModel;
import Pck_Model.DespesaModel;
import Pck_Model.LucroModel;
import Pck_Model.PecaModel;
import Pck_Model.VendaModel;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.font.TextAttribute;
import java.awt.image.BufferedImage;
import java.io.File;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

public class RelatorioView extends JFrame {
    private static final Color COR_FUNDO = new Color(247, 247, 250);
    private static final Color COR_TEXTO = new Color(24, 24, 27);
    private static final Color COR_TEXTO_SECUNDARIO = new Color(113, 113, 122);
    private static final Color COR_TEXTO_SUAVE = new Color(161, 161, 170);
    private static final Color COR_BORDA = new Color(228, 228, 231);
    private static final Color COR_ROTULO = new Color(63, 63, 70);
    private static final Color COR_FUNDO_ABAS = new Color(244, 244, 245);
    private static final Color COR_DESTAQUE = new Color(219, 39, 119);
    private static final Color COR_LUCRO = new Color(22, 128, 61);
    private static final Color COR_PREJUIZO = new Color(220, 38, 38);

    private static final String NOME_FONTE = "Segoe UI";

    private static final DateTimeFormatter FORMATO_DATA_EXIBICAO = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_DATA_ENTRADA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final NumberFormat FORMATO_MOEDA = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));
    private static final String[] NOMES_MESES = {
            "Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
            "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};

    private static final String[] NOMES_ABAS = {"Peças", "Clientes", "Vendas", "Despesas", "Lucro"};

    private static final String[] ICONES_ABAS = {
            "icone_Peca.png", "icone_Cliente.png", "icone_Venda.png", "icone_Despesas.png", "icone_Lucro.png"};
    private static final int TAMANHO_ICONE_ABA = 18;

    private static final String[] CATEGORIAS_PECA = {
            "Camiseta", "Camisa", "Calça", "Bermuda", "Jaqueta", "Moletom", "Tênis", "Outro"};
    private static final String[] CONDICOES_PECA = {"Nova", "Seminova", "Usada"};
    private static final String[] SITUACOES_PECA = {"COMPRADA", "EM_TRANSITO", "DISPONIVEL", "VENDIDA"};
    private static final String[] SIGLAS_ESTADOS = {
            "", "AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA", "MT", "MS",
            "MG", "PA", "PB", "PR", "PE", "PI", "RJ", "RN", "RS", "RO", "RR", "SC",
            "SP", "SE", "TO"};
    private static final String[] CATEGORIAS_DESPESA = {"FRETE", "TAXA_IMPORTACAO", "EMBALAGEM", "MARKETING", "OUTROS"};
    private static final String[] FORMAS_PAGAMENTO = {"PIX", "DINHEIRO", "CARTAO"};
    private static final String CARTAO_PESQUISA = "pesquisa";
    private static final String CARTAO_ANO = "ano";

    private static final int ABA_PECAS = 0;
    private static final int ABA_CLIENTES = 1;
    private static final int ABA_VENDAS = 2;
    private static final int ABA_DESPESAS = 3;
    private static final int ABA_LUCRO = 4;

    private final PecaControl pecaControl = new PecaControl();
    private final ClienteControl clienteControl = new ClienteControl();
    private final VendaControl vendaControl = new VendaControl();
    private final DespesaControl despesaControl = new DespesaControl();
    private final LucroControl lucroControl = new LucroControl();

    private final DefaultTableModel modeloTabelaPecas = criarModeloTabela(new int[]{0, 10}, "Código", "Nome", "Marca", "Categoria",
            "Tamanho", "Cor", "Condição", "Data compra", "Valor €", "Cotação", "Custo R$", "Situação");
    private final DefaultTableModel modeloTabelaClientes = criarModeloTabela(new int[]{0}, "Código", "Nome", "Telefone", "CPF",
            "Cidade", "UF");
    private final DefaultTableModel modeloTabelaVendas = criarModeloTabela(new int[]{0}, "Código", "Cliente", "Peça", "Data",
            "Valor", "Pagamento");
    private final DefaultTableModel modeloTabelaDespesas = criarModeloTabela(new int[]{0}, "Código", "Descrição", "Categoria",
            "Data", "Valor");
    private final DefaultTableModel modeloTabelaLucro = criarModeloTabela(new int[]{0, 1, 2, 3, 4}, "Mês", "Total vendido", "Custo das peças",
            "Despesas", "Lucro");

    private final JTable[] tabelasPorAba = new JTable[NOMES_ABAS.length];

    private ArrayList<PecaModel> listaPecas = new ArrayList<>();
    private ArrayList<ClienteModel> listaClientes = new ArrayList<>();
    private ArrayList<VendaModel> listaVendas = new ArrayList<>();
    private ArrayList<DespesaModel> listaDespesas = new ArrayList<>();

    private final JComboBox<ClienteModel> cbClienteVenda = new JComboBox<>();
    private final JComboBox<PecaModel> cbPecaVenda = new JComboBox<>();

    private final JLabel lblTotalPecas = criarRotuloValorResumo();
    private final JLabel lblPecasNaoVendidas = criarRotuloValorResumo();
    private final JLabel lblTotalClientes = criarRotuloValorResumo();
    private final JLabel lblTotalVendas = criarRotuloValorResumo();
    private final JLabel lblValorTotalVendas = criarRotuloValorResumo();
    private final JLabel lblTotalDespesas = criarRotuloValorResumo();
    private final JLabel lblValorTotalDespesas = criarRotuloValorResumo();
    private final JLabel lblValorLucroAno = criarRotuloValorResumo();
    private final JLabel lblTituloLucroAno = new JLabel("Lucro do ano");

    private final JButton btnVoltar = new JButton("‹  Voltar");
    private final JTextField txtPesquisa = new CampoTextoComDica("Nome, marca, cliente, CPF, categoria...");
    private final JTextField txtAno = new JTextField();
    private final JButton btnCalcular = criarBotao("Calcular", true);
    private final JButton btnConsultar = criarBotao("Consultar", true);
    private final JButton btnLimpar = criarBotao("Limpar", false);
    private final JButton btnAlterar = criarBotao("Alterar", false);
    private final JButton btnExcluir = criarBotao("Excluir", false);

    private final CardLayout layoutConteudo = new CardLayout();
    private final JPanel painelConteudo = new JPanel(layoutConteudo);
    private final CardLayout layoutFerramentas = new CardLayout();
    private final JPanel painelFerramentas = new JPanel(layoutFerramentas);
    private final JButton[] botoesAba = new JButton[NOMES_ABAS.length];
    private int indiceAbaAtual = 0;

    public RelatorioView() {
        setTitle("Sev Company - Relatório");
        setSize(1100, 720);
        setMinimumSize(new Dimension(900, 650));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        txtAno.setText(String.valueOf(LocalDate.now().getYear()));

        montarTela();
        registrarEventos();
        setVisible(true);
        selecionarAba(ABA_PECAS);
    }

    private void montarTela() {
        JPanel painelCartao = new JPanel(new BorderLayout(0, 18));
        painelCartao.setBackground(Color.WHITE);
        painelCartao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA), BorderFactory.createEmptyBorder(28, 40, 30, 40)));
        painelCartao.add(montarPainelSuperior(), BorderLayout.NORTH);
        painelCartao.add(montarConteudo(), BorderLayout.CENTER);
        configurarEditoresTabelas();

        JPanel painelFundo = new JPanel(new BorderLayout());
        painelFundo.setBackground(COR_FUNDO);
        painelFundo.setBorder(BorderFactory.createEmptyBorder(36, 64, 36, 64));
        painelFundo.add(painelCartao, BorderLayout.CENTER);
        add(painelFundo, BorderLayout.CENTER);
    }

    private void registrarEventos() {
        btnVoltar.addActionListener(evento -> dispose());

        for (int indiceAba = 0; indiceAba < botoesAba.length; indiceAba++) {
            final int abaSelecionada = indiceAba;
            botoesAba[indiceAba].addActionListener(evento -> selecionarAba(abaSelecionada));
        }

        btnConsultar.addActionListener(evento -> consultarAbaAtual());
        txtPesquisa.addActionListener(evento -> consultarAbaAtual());
        btnLimpar.addActionListener(evento -> limparPesquisa());
        btnAlterar.addActionListener(evento -> alterarRegistroSelecionado());
        btnExcluir.addActionListener(evento -> excluirRegistroSelecionado());

        btnCalcular.addActionListener(evento -> calcularLucro());
        txtAno.addActionListener(evento -> calcularLucro());
    }

    private JPanel montarPainelSuperior() {
        JLabel lblAreaRelatorios = new JLabel("ÁREA DE RELATÓRIOS");
        lblAreaRelatorios.setFont(aplicarEspacamentoLetras(new Font(NOME_FONTE, Font.BOLD, 10), 0.2f));
        lblAreaRelatorios.setForeground(COR_TEXTO_SUAVE);
        lblAreaRelatorios.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblTitulo = new JLabel("Visão geral do negócio");
        lblTitulo.setFont(new Font(NOME_FONTE, Font.BOLD, 26));
        lblTitulo.setForeground(COR_TEXTO);
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel painelTopo = new JPanel();
        painelTopo.setLayout(new BoxLayout(painelTopo, BoxLayout.Y_AXIS));
        painelTopo.setOpaque(false);
        painelTopo.add(montarCabecalho());
        painelTopo.add(Box.createVerticalStrut(6));
        painelTopo.add(lblAreaRelatorios);
        painelTopo.add(Box.createVerticalStrut(8));
        painelTopo.add(lblTitulo);
        painelTopo.add(Box.createVerticalStrut(22));
        painelTopo.add(montarSeletorDeAbas());
        painelTopo.add(Box.createVerticalStrut(20));
        painelTopo.add(montarFerramentas());
        return painelTopo;
    }

    private JPanel montarCabecalho() {
        btnVoltar.setFont(new Font(NOME_FONTE, Font.PLAIN, 13));
        btnVoltar.setForeground(COR_TEXTO_SECUNDARIO);
        btnVoltar.setContentAreaFilled(false);
        btnVoltar.setBorderPainted(false);
        btnVoltar.setFocusPainted(false);
        btnVoltar.setMargin(new Insets(0, 0, 0, 0));
        btnVoltar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel lblNomeEmpresa = new JLabel("Sev Company", SwingConstants.RIGHT);
        lblNomeEmpresa.setFont(new Font(NOME_FONTE, Font.BOLD, 13));
        lblNomeEmpresa.setForeground(COR_TEXTO);

        JLabel lblPainelAdministrativo = new JLabel("PAINEL ADMINISTRATIVO", SwingConstants.RIGHT);
        lblPainelAdministrativo.setFont(aplicarEspacamentoLetras(new Font(NOME_FONTE, Font.BOLD, 9), 0.12f));
        lblPainelAdministrativo.setForeground(COR_TEXTO_SUAVE);

        JPanel painelTextos = new JPanel(new GridLayout(2, 1));
        painelTextos.setOpaque(false);
        painelTextos.add(lblNomeEmpresa);
        painelTextos.add(lblPainelAdministrativo);

        JLabel lblLogo = new JLabel();
        ImageIcon logo = carregarLogo();
        if (logo != null) {
            lblLogo.setIcon(criarLogoCircular(logo.getImage(), 34, 2));
        }

        JPanel painelMarca = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        painelMarca.setOpaque(false);
        painelMarca.add(painelTextos);
        painelMarca.add(lblLogo);

        JPanel painelVoltar = new JPanel(new GridBagLayout());
        painelVoltar.setOpaque(false);
        painelVoltar.add(btnVoltar);

        JPanel painelCabecalho = new JPanel(new BorderLayout());
        painelCabecalho.setOpaque(false);
        painelCabecalho.add(painelVoltar, BorderLayout.WEST);
        painelCabecalho.add(painelMarca, BorderLayout.EAST);
        painelCabecalho.setMaximumSize(new Dimension(Integer.MAX_VALUE, painelCabecalho.getPreferredSize().height));
        painelCabecalho.setAlignmentX(Component.LEFT_ALIGNMENT);
        return painelCabecalho;
    }

    private JPanel montarSeletorDeAbas() {
        JPanel painelSeletor = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        painelSeletor.setBackground(COR_FUNDO_ABAS);
        painelSeletor.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA), BorderFactory.createEmptyBorder(3, 3, 3, 3)));

        for (int indiceAba = 0; indiceAba < NOMES_ABAS.length; indiceAba++) {
            botoesAba[indiceAba] = criarBotaoAba(NOMES_ABAS[indiceAba], carregarIcone(ICONES_ABAS[indiceAba], TAMANHO_ICONE_ABA));
            painelSeletor.add(botoesAba[indiceAba]);
        }

        JPanel painelAbas = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        painelAbas.setOpaque(false);
        painelAbas.add(painelSeletor);
        painelAbas.setMaximumSize(new Dimension(Integer.MAX_VALUE, painelAbas.getPreferredSize().height));
        painelAbas.setAlignmentX(Component.LEFT_ALIGNMENT);
        return painelAbas;
    }

    private JPanel montarFerramentas() {
        JLabel lblPesquisar = new JLabel("Pesquisar");
        lblPesquisar.setFont(new Font(NOME_FONTE, Font.BOLD, 12));
        lblPesquisar.setForeground(COR_ROTULO);

        aplicarEstiloCampo(txtPesquisa);
        txtPesquisa.setPreferredSize(new Dimension(320, 38));

        JPanel painelPesquisa = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        painelPesquisa.setOpaque(false);
        painelPesquisa.add(lblPesquisar);
        painelPesquisa.add(Box.createHorizontalStrut(10));
        painelPesquisa.add(txtPesquisa);
        painelPesquisa.add(Box.createHorizontalStrut(10));
        painelPesquisa.add(btnConsultar);
        painelPesquisa.add(Box.createHorizontalStrut(8));
        painelPesquisa.add(btnLimpar);

        JPanel painelAcoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        painelAcoes.setOpaque(false);
        JLabel lblDicaEdicao = new JLabel("Dois cliques na célula para editar");
        lblDicaEdicao.setFont(new Font(NOME_FONTE, Font.PLAIN, 12));
        lblDicaEdicao.setForeground(COR_TEXTO_SUAVE);
        painelAcoes.add(lblDicaEdicao);
        painelAcoes.add(Box.createHorizontalStrut(12));
        painelAcoes.add(btnAlterar);
        painelAcoes.add(Box.createHorizontalStrut(8));
        painelAcoes.add(btnExcluir);

        JPanel painelBarraPesquisa = new JPanel(new BorderLayout());
        painelBarraPesquisa.setOpaque(false);
        painelBarraPesquisa.add(painelPesquisa, BorderLayout.WEST);
        painelBarraPesquisa.add(painelAcoes, BorderLayout.EAST);

        JLabel lblAno = new JLabel("Ano");
        lblAno.setFont(new Font(NOME_FONTE, Font.BOLD, 12));
        lblAno.setForeground(COR_ROTULO);

        aplicarEstiloCampo(txtAno);
        txtAno.setPreferredSize(new Dimension(110, 38));

        JPanel painelAno = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        painelAno.setOpaque(false);
        painelAno.add(lblAno);
        painelAno.add(Box.createHorizontalStrut(10));
        painelAno.add(txtAno);
        painelAno.add(Box.createHorizontalStrut(10));
        painelAno.add(btnCalcular);

        painelFerramentas.setOpaque(false);
        painelFerramentas.add(painelBarraPesquisa, CARTAO_PESQUISA);
        painelFerramentas.add(painelAno, CARTAO_ANO);
        painelFerramentas.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        painelFerramentas.setAlignmentX(Component.LEFT_ALIGNMENT);
        return painelFerramentas;
    }

    private JPanel montarConteudo() {
        painelConteudo.setOpaque(false);

        painelConteudo.add(criarAba(modeloTabelaPecas, ABA_PECAS,
                criarCartaoResumo("Peças cadastradas", lblTotalPecas),
                criarCartaoResumo("Ainda não vendidas", lblPecasNaoVendidas)), NOMES_ABAS[ABA_PECAS]);
        painelConteudo.add(criarAba(modeloTabelaClientes, ABA_CLIENTES,
                criarCartaoResumo("Clientes cadastrados", lblTotalClientes)), NOMES_ABAS[ABA_CLIENTES]);
        painelConteudo.add(criarAba(modeloTabelaVendas, ABA_VENDAS,
                criarCartaoResumo("Vendas realizadas", lblTotalVendas),
                criarCartaoResumo("Valor total vendido", lblValorTotalVendas)), NOMES_ABAS[ABA_VENDAS]);
        painelConteudo.add(criarAba(modeloTabelaDespesas, ABA_DESPESAS,
                criarCartaoResumo("Despesas lançadas", lblTotalDespesas),
                criarCartaoResumo("Valor total de despesas", lblValorTotalDespesas)), NOMES_ABAS[ABA_DESPESAS]);

        JLabel lblFormulaLucro = new JLabel("Lucro = total vendido - custo das peças vendidas - despesas");
        lblFormulaLucro.setFont(new Font(NOME_FONTE, Font.PLAIN, 12));
        lblFormulaLucro.setForeground(COR_TEXTO_SUAVE);
        painelConteudo.add(criarAba(modeloTabelaLucro, ABA_LUCRO,
                criarCartaoResumo(lblTituloLucroAno, lblValorLucroAno), lblFormulaLucro), NOMES_ABAS[ABA_LUCRO]);

        return painelConteudo;
    }

    private JPanel criarAba(DefaultTableModel modelo, int indice, JComponent... componentesResumo) {
        JPanel painelResumo = new JPanel();
        painelResumo.setLayout(new BoxLayout(painelResumo, BoxLayout.X_AXIS));
        painelResumo.setOpaque(false);
        for (JComponent componenteResumo : componentesResumo) {
            painelResumo.add(componenteResumo);
            painelResumo.add(Box.createHorizontalStrut(12));
        }
        painelResumo.add(Box.createHorizontalGlue());

        JPanel painelAba = new JPanel(new BorderLayout(0, 16));
        painelAba.setOpaque(false);
        painelAba.add(criarTabela(modelo, indice), BorderLayout.CENTER);
        painelAba.add(painelResumo, BorderLayout.SOUTH);
        return painelAba;
    }

    private void selecionarAba(int indice) {
        indiceAbaAtual = indice;
        for (int indiceAba = 0; indiceAba < botoesAba.length; indiceAba++) {
            marcarAba(botoesAba[indiceAba], indiceAba == indice);
        }
        layoutConteudo.show(painelConteudo, NOMES_ABAS[indice]);
        layoutFerramentas.show(painelFerramentas, indice == ABA_LUCRO ? CARTAO_ANO : CARTAO_PESQUISA);
        txtPesquisa.setText("");

        consultarAbaAtual();
    }

    private int obterLinhaSelecionada() {
        JTable tabelaAtual = tabelasPorAba[indiceAbaAtual];
        int linhaNaTela = tabelaAtual.getSelectedRow();
        if (linhaNaTela < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um registro na tabela.");
            return -1;
        }
        return tabelaAtual.convertRowIndexToModel(linhaNaTela);
    }

    private void carregarOpcoesVenda() throws SQLException {
        cbClienteVenda.removeAllItems();
        for (ClienteModel cliente : clienteControl.consultar()) {
            cbClienteVenda.addItem(cliente);
        }
        cbPecaVenda.removeAllItems();
        for (PecaModel peca : pecaControl.consultar()) {
            cbPecaVenda.addItem(peca);
        }
    }

    private void alterarRegistroSelecionado() {
        JTable tabelaAtual = tabelasPorAba[indiceAbaAtual];
        if (tabelaAtual.isEditing()) {
            tabelaAtual.getCellEditor().stopCellEditing();
        }

        int linhaSelecionada = obterLinhaSelecionada();
        if (linhaSelecionada < 0) {
            return;
        }

        try {
            switch (indiceAbaAtual) {
                case ABA_PECAS:
                    alterarPeca(linhaSelecionada);
                    break;
                case ABA_CLIENTES:
                    alterarCliente(linhaSelecionada);
                    break;
                case ABA_VENDAS:
                    alterarVenda(linhaSelecionada);
                    break;
                case ABA_DESPESAS:
                    alterarDespesa(linhaSelecionada);
                    break;
                default:
                    return;
            }
            JOptionPane.showMessageDialog(this, "Registro alterado com sucesso.");
            consultarAbaAtual();
        } catch (NumberFormatException excecao) {
            JOptionPane.showMessageDialog(this, "Os valores devem ser números. Ex: 35,00");
        } catch (DateTimeParseException excecao) {
            JOptionPane.showMessageDialog(this, "Data inválida. Use o formato dd/mm/aaaa. Ex: 25/11/2026");
        } catch (IllegalArgumentException excecao) {
            JOptionPane.showMessageDialog(this, excecao.getMessage());
        } catch (SQLException excecao) {
            exibirErroBancoDados(excecao);
        }
    }

    private void alterarPeca(int linha) throws SQLException {
        pecaControl.alterar(
                listaPecas.get(linha).getCodigo(),
                lerTextoCelula(modeloTabelaPecas, linha, 1),
                lerTextoCelula(modeloTabelaPecas, linha, 2),
                lerTextoCelula(modeloTabelaPecas, linha, 3),
                lerTextoCelula(modeloTabelaPecas, linha, 4),
                lerTextoCelula(modeloTabelaPecas, linha, 5),
                lerTextoCelula(modeloTabelaPecas, linha, 6),
                lerDataCelula(modeloTabelaPecas, linha, 7),
                lerValorCelula(modeloTabelaPecas, linha, 8),
                lerValorCelula(modeloTabelaPecas, linha, 9),
                lerTextoCelula(modeloTabelaPecas, linha, 11)
        );
    }

    private void alterarCliente(int linha) throws SQLException {
        clienteControl.alterar(
                listaClientes.get(linha).getCodigo(),
                lerTextoCelula(modeloTabelaClientes, linha, 1),
                converterVazioParaNulo(lerTextoCelula(modeloTabelaClientes, linha, 2)),
                converterVazioParaNulo(lerTextoCelula(modeloTabelaClientes, linha, 3)),
                converterVazioParaNulo(lerTextoCelula(modeloTabelaClientes, linha, 4)),
                converterVazioParaNulo(lerTextoCelula(modeloTabelaClientes, linha, 5))
        );
    }

    private void alterarVenda(int linha) throws SQLException {
        VendaModel vendaOriginal = listaVendas.get(linha);

        Object valorCliente = modeloTabelaVendas.getValueAt(linha, 1);
        int codigoCliente = valorCliente instanceof ClienteModel
                ? ((ClienteModel) valorCliente).getCodigo()
                : vendaOriginal.getCodigoCliente();

        Object valorPeca = modeloTabelaVendas.getValueAt(linha, 2);
        int codigoPeca = valorPeca instanceof PecaModel
                ? ((PecaModel) valorPeca).getCodigo()
                : vendaOriginal.getCodigoPeca();

        vendaControl.alterar(
                vendaOriginal.getCodigo(),
                codigoCliente,
                codigoPeca,
                lerDataCelula(modeloTabelaVendas, linha, 3),
                lerValorCelula(modeloTabelaVendas, linha, 4),
                lerTextoCelula(modeloTabelaVendas, linha, 5)
        );
    }

    private void alterarDespesa(int linha) throws SQLException {
        despesaControl.alterar(
                listaDespesas.get(linha).getCodigo(),
                lerTextoCelula(modeloTabelaDespesas, linha, 1),
                lerTextoCelula(modeloTabelaDespesas, linha, 2),
                lerDataCelula(modeloTabelaDespesas, linha, 3),
                lerValorCelula(modeloTabelaDespesas, linha, 4)
        );
    }

    private String lerTextoCelula(DefaultTableModel modelo, int linha, int coluna) {
        Object valor = modelo.getValueAt(linha, coluna);
        return valor == null ? "" : valor.toString().trim();
    }

    private String converterVazioParaNulo(String texto) {
        return texto.isEmpty() ? null : texto;
    }

    private LocalDate lerDataCelula(DefaultTableModel modelo, int linha, int coluna) {
        String texto = lerTextoCelula(modelo, linha, coluna);
        return texto.isEmpty() ? null : LocalDate.parse(texto, FORMATO_DATA_ENTRADA);
    }

    private BigDecimal lerValorCelula(DefaultTableModel modelo, int linha, int coluna) {
        Object valor = modelo.getValueAt(linha, coluna);
        if (valor instanceof BigDecimal) {
            return (BigDecimal) valor;
        }
        String texto = lerTextoCelula(modelo, linha, coluna)
                .replace("R$", "")
                .replace("\u00a0", "")
                .replace(" ", "");
        if (texto.isEmpty()) {
            return null;
        }
        if (texto.contains(",")) {
            texto = texto.replace(".", "").replace(",", ".");
        }
        return new BigDecimal(texto);
    }

    private void excluirRegistroSelecionado() {
        int linhaSelecionada = obterLinhaSelecionada();
        if (linhaSelecionada < 0) {
            return;
        }

        int opcaoEscolhida = JOptionPane.showConfirmDialog(this,
                "Deseja excluir o registro selecionado?",
                "Confirmar exclusão", JOptionPane.YES_NO_OPTION);
        if (opcaoEscolhida != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            switch (indiceAbaAtual) {
                case ABA_PECAS:
                    pecaControl.remover(listaPecas.get(linhaSelecionada).getCodigo());
                    break;
                case ABA_CLIENTES:
                    clienteControl.remover(listaClientes.get(linhaSelecionada).getCodigo());
                    break;
                case ABA_VENDAS:
                    vendaControl.remover(listaVendas.get(linhaSelecionada).getCodigo());
                    break;
                case ABA_DESPESAS:
                    despesaControl.remover(listaDespesas.get(linhaSelecionada).getCodigo());
                    break;
                default:
                    return;
            }
            JOptionPane.showMessageDialog(this, "Registro excluído com sucesso.");
            consultarAbaAtual();
        } catch (SQLException excecao) {
            exibirErroBancoDados(excecao);
        }
    }

    private void limparPesquisa() {
        txtPesquisa.setText("");
        consultarAbaAtual();
    }

    private void consultarAbaAtual() {
        switch (indiceAbaAtual) {
            case ABA_PECAS:
                consultarPecas();
                break;
            case ABA_CLIENTES:
                consultarClientes();
                break;
            case ABA_VENDAS:
                consultarVendas();
                break;
            case ABA_DESPESAS:
                consultarDespesas();
                break;
            default:
                calcularLucro();
                return;
        }
        aplicarPesquisa();
    }

    @SuppressWarnings("unchecked")
    private void aplicarPesquisa() {
        if (indiceAbaAtual == ABA_LUCRO) {
            return;
        }
        TableRowSorter<DefaultTableModel> ordenadorTabela =
                (TableRowSorter<DefaultTableModel>) tabelasPorAba[indiceAbaAtual].getRowSorter();
        String textoPesquisa = txtPesquisa.getText().trim();
        if (textoPesquisa.isEmpty()) {
            ordenadorTabela.setRowFilter(null);
        } else {
            ordenadorTabela.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(textoPesquisa)));
            if (tabelasPorAba[indiceAbaAtual].getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "Nenhum registro encontrado para \"" + textoPesquisa + "\".");
            }
        }
    }

    private void consultarPecas() {
        try {
            int quantidadeNaoVendidas = 0;
            modeloTabelaPecas.setRowCount(0);
            listaPecas = pecaControl.consultar();
            for (PecaModel peca : listaPecas) {
                modeloTabelaPecas.addRow(new Object[]{
                        peca.getCodigo(),
                        peca.getNome(),
                        peca.getMarca(),
                        peca.getCategoria(),
                        peca.getTamanho(),
                        peca.getCor(),
                        peca.getCondicao(),
                        formatarData(peca.getDataCompra()),
                        peca.getValorEuro(),
                        peca.getCotacaoEuro(),
                        formatarMoeda(peca.getCustoReal()),
                        peca.getSituacao()
                });
                if (!"VENDIDA".equals(peca.getSituacao())) {
                    quantidadeNaoVendidas++;
                }
            }
            lblTotalPecas.setText(String.valueOf(pecaControl.consultarTotal()));
            lblPecasNaoVendidas.setText(String.valueOf(quantidadeNaoVendidas));
        } catch (SQLException excecao) {
            exibirErroBancoDados(excecao);
        }
    }

    private void consultarClientes() {
        try {
            modeloTabelaClientes.setRowCount(0);
            listaClientes = clienteControl.consultar();
            for (ClienteModel cliente : listaClientes) {
                modeloTabelaClientes.addRow(new Object[]{
                        cliente.getCodigo(),
                        cliente.getNome(),
                        cliente.getTelefone(),
                        cliente.getCpf(),
                        cliente.getCidade(),
                        cliente.getEstado()
                });
            }
            lblTotalClientes.setText(String.valueOf(clienteControl.consultarTotal()));
        } catch (SQLException excecao) {
            exibirErroBancoDados(excecao);
        }
    }

    private void consultarVendas() {
        try {
            BigDecimal valorTotal = BigDecimal.ZERO;
            modeloTabelaVendas.setRowCount(0);
            listaVendas = vendaControl.consultar();
            for (VendaModel venda : listaVendas) {
                modeloTabelaVendas.addRow(new Object[]{
                        venda.getCodigo(),
                        venda.getNomeCliente(),
                        venda.getDescricaoPeca(),
                        formatarData(venda.getDataVenda()),
                        formatarMoeda(venda.getValorVenda()),
                        venda.getFormaPagamento()
                });
                if (venda.getValorVenda() != null) {
                    valorTotal = valorTotal.add(venda.getValorVenda());
                }
            }
            carregarOpcoesVenda();
            lblTotalVendas.setText(String.valueOf(vendaControl.consultarTotal()));
            lblValorTotalVendas.setText(FORMATO_MOEDA.format(valorTotal));
        } catch (SQLException excecao) {
            exibirErroBancoDados(excecao);
        }
    }

    private void consultarDespesas() {
        try {
            BigDecimal valorTotal = BigDecimal.ZERO;
            modeloTabelaDespesas.setRowCount(0);
            listaDespesas = despesaControl.consultar();
            for (DespesaModel despesa : listaDespesas) {
                modeloTabelaDespesas.addRow(new Object[]{
                        despesa.getCodigo(),
                        despesa.getDescricao(),
                        despesa.getCategoria(),
                        formatarData(despesa.getDataDespesa()),
                        formatarMoeda(despesa.getValor())
                });
                if (despesa.getValor() != null) {
                    valorTotal = valorTotal.add(despesa.getValor());
                }
            }
            lblTotalDespesas.setText(String.valueOf(despesaControl.consultarTotal()));
            lblValorTotalDespesas.setText(FORMATO_MOEDA.format(valorTotal));
        } catch (SQLException excecao) {
            exibirErroBancoDados(excecao);
        }
    }

    private void calcularLucro() {
        int ano;
        try {
            ano = Integer.parseInt(txtAno.getText().trim());
        } catch (NumberFormatException excecao) {
            JOptionPane.showMessageDialog(this, "Digite um ano válido. Ex: 2026");
            return;
        }

        try {
            modeloTabelaLucro.setRowCount(0);
            for (LucroModel lucroDoMes : lucroControl.consultarLucroPorMes(ano)) {
                modeloTabelaLucro.addRow(new Object[]{
                        NOMES_MESES[lucroDoMes.getMes() - 1],
                        formatarMoeda(lucroDoMes.getTotalVendido()),
                        formatarMoeda(lucroDoMes.getCustoPecasVendidas()),
                        formatarMoeda(lucroDoMes.getTotalDespesas()),
                        formatarMoeda(lucroDoMes.getLucro())
                });
            }

            BigDecimal lucroDoAno = lucroControl.consultarLucroDoAno(ano);
            lblTituloLucroAno.setText("Lucro de " + ano);
            lblValorLucroAno.setText(FORMATO_MOEDA.format(lucroDoAno));
            lblValorLucroAno.setForeground(lucroDoAno.signum() >= 0 ? COR_LUCRO : COR_PREJUIZO);
        } catch (SQLException excecao) {
            exibirErroBancoDados(excecao);
        }
    }

    private DefaultTableModel criarModeloTabela(int[] colunasNaoEditaveis, String... nomesColunas) {
        return new DefaultTableModel(nomesColunas, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                for (int colunaNaoEditavel : colunasNaoEditaveis) {
                    if (colunaNaoEditavel == coluna) {
                        return false;
                    }
                }
                return true;
            }
        };
    }

    private void configurarEditoresTabelas() {
        definirEditorComLista(tabelasPorAba[ABA_PECAS], 3, new JComboBox<>(CATEGORIAS_PECA));
        definirEditorComLista(tabelasPorAba[ABA_PECAS], 6, new JComboBox<>(CONDICOES_PECA));
        definirEditorComLista(tabelasPorAba[ABA_PECAS], 11, new JComboBox<>(SITUACOES_PECA));
        definirEditorComLista(tabelasPorAba[ABA_CLIENTES], 5, new JComboBox<>(SIGLAS_ESTADOS));
        definirEditorComLista(tabelasPorAba[ABA_VENDAS], 1, cbClienteVenda);
        definirEditorComLista(tabelasPorAba[ABA_VENDAS], 2, cbPecaVenda);
        definirEditorComLista(tabelasPorAba[ABA_VENDAS], 5, new JComboBox<>(FORMAS_PAGAMENTO));
        definirEditorComLista(tabelasPorAba[ABA_DESPESAS], 2, new JComboBox<>(CATEGORIAS_DESPESA));
    }

    private void definirEditorComLista(JTable tabela, int coluna, JComboBox<?> caixaOpcoes) {
        tabela.getColumnModel().getColumn(coluna).setCellEditor(new DefaultCellEditor(caixaOpcoes));
    }

    private JScrollPane criarTabela(DefaultTableModel modelo, int indice) {
        JTable tabela = new JTable(modelo);
        tabela.setRowSorter(new TableRowSorter<>(modelo));
        tabela.setRowHeight(22);
        tabela.getTableHeader().setReorderingAllowed(false);

        Color corDaGrade = tabela.getGridColor();
        tabela.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tabelaCabecalho, Object valor, boolean selecionada,
                                                           boolean foco, int linha, int coluna) {
                super.getTableCellRendererComponent(tabelaCabecalho, valor, false, false, linha, coluna);
                setFont(new Font("Arial", Font.BOLD, 12));
                setForeground(COR_TEXTO);
                setBackground(Color.WHITE);
                setOpaque(true);
                setHorizontalAlignment(SwingConstants.LEFT);
                setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 1, corDaGrade),
                        BorderFactory.createEmptyBorder(4, 4, 4, 4)));
                return this;
            }
        });

        tabela.setFillsViewportHeight(true);
        tabela.putClientProperty("terminateEditOnFocusLost", Boolean.TRUE);
        tabelasPorAba[indice] = tabela;

        JScrollPane painelRolagem = new JScrollPane(tabela);
        painelRolagem.getViewport().setBackground(Color.WHITE);
        return painelRolagem;
    }

    private JLabel criarRotuloValorResumo() {
        JLabel lblValor = new JLabel("-");
        lblValor.setFont(new Font(NOME_FONTE, Font.BOLD, 18));
        lblValor.setForeground(COR_TEXTO);
        return lblValor;
    }

    private JPanel criarCartaoResumo(String titulo, JLabel lblValor) {
        return criarCartaoResumo(new JLabel(titulo), lblValor);
    }

    private JPanel criarCartaoResumo(JLabel lblTitulo, JLabel lblValor) {
        lblTitulo.setFont(new Font(NOME_FONTE, Font.PLAIN, 12));
        lblTitulo.setForeground(COR_TEXTO_SECUNDARIO);

        JPanel painelTextos = new JPanel(new GridLayout(2, 1, 0, 2));
        painelTextos.setOpaque(false);
        painelTextos.add(lblTitulo);
        painelTextos.add(lblValor);

        JPanel painelResumo = new JPanel(new BorderLayout()) {
            @Override
            public Dimension getMaximumSize() {
                return getPreferredSize();
            }
        };
        painelResumo.setOpaque(false);
        painelResumo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA), BorderFactory.createEmptyBorder(10, 18, 10, 28)));
        painelResumo.add(painelTextos, BorderLayout.CENTER);
        return painelResumo;
    }

    private JButton criarBotao(String texto, boolean botaoPrincipal) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font(NOME_FONTE, Font.BOLD, 13));
        botao.setForeground(botaoPrincipal ? Color.WHITE : COR_TEXTO);
        botao.setBackground(botaoPrincipal ? COR_DESTAQUE : Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(botaoPrincipal ? COR_DESTAQUE : COR_BORDA),
                BorderFactory.createEmptyBorder(9, 21, 9, 21)));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return botao;
    }

    private JButton criarBotaoAba(String texto, ImageIcon icone) {
        JButton botaoAba = new JButton(texto, icone);
        botaoAba.setIconTextGap(8);
        botaoAba.setFont(new Font(NOME_FONTE, Font.PLAIN, 13));
        botaoAba.setForeground(COR_TEXTO);
        botaoAba.setFocusPainted(false);
        botaoAba.setRolloverEnabled(false);
        botaoAba.setCursor(new Cursor(Cursor.HAND_CURSOR));
        marcarAba(botaoAba, false);
        return botaoAba;
    }

    private void marcarAba(JButton botaoAba, boolean selecionada) {
        Color corFundo = selecionada ? Color.WHITE : COR_FUNDO_ABAS;
        botaoAba.setBackground(corFundo);
        botaoAba.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(selecionada ? COR_BORDA : corFundo),
                BorderFactory.createEmptyBorder(7, 17, 7, 19)));
    }

    private void aplicarEstiloCampo(JTextField campo) {
        campo.setFont(new Font(NOME_FONTE, Font.PLAIN, 13));
        campo.setForeground(COR_TEXTO);
        campo.setBackground(Color.WHITE);
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA), BorderFactory.createEmptyBorder(0, 12, 0, 12)));
    }

    private String formatarData(LocalDate data) {
        return data == null ? "" : data.format(FORMATO_DATA_EXIBICAO);
    }

    private String formatarMoeda(BigDecimal valor) {
        return valor == null ? "" : FORMATO_MOEDA.format(valor);
    }

    private void exibirErroBancoDados(SQLException excecao) {
        String estadoSql = excecao.getSQLState() == null ? "" : excecao.getSQLState();
        if (estadoSql.startsWith("23")) {
            JOptionPane.showMessageDialog(this,
                    "Não é possível excluir: este registro está sendo usado em outro cadastro (por exemplo, em uma venda).");
        } else if ("45000".equals(estadoSql)) {
            JOptionPane.showMessageDialog(this, excecao.getMessage());
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao acessar o banco: " + excecao.getMessage());
        }
    }

    private Font aplicarEspacamentoLetras(Font fonte, float espacamento) {
        Map<TextAttribute, Object> atributos = new HashMap<>();
        atributos.put(TextAttribute.TRACKING, espacamento);
        return fonte.deriveFont(atributos);
    }

    private ImageIcon carregarIcone(String nomeArquivo, int tamanho) {
        ImageIcon icone = null;

        String nomePlural = nomeArquivo.replace(".png", "s.png");
        String nomeSingular = nomeArquivo.replace("s.png", ".png");
        String[] nomesPossiveis = {nomeArquivo, nomePlural, nomeSingular};

        for (String nome : nomesPossiveis) {
            URL url = getClass().getResource("/imagem/" + nome);
            File arquivo = new File("src/imagem/" + nome);
            if (url != null) {
                icone = new ImageIcon(url);
                break;
            } else if (arquivo.exists()) {
                icone = new ImageIcon(arquivo.getAbsolutePath());
                break;
            }
        }

        if (icone == null) {
            System.out.println("Ícone não encontrado: " + nomeArquivo);
            return null;
        }

        Image imagemReduzida = icone.getImage().getScaledInstance(tamanho, tamanho, Image.SCALE_SMOOTH);
        return new ImageIcon(imagemReduzida);
    }

    private ImageIcon criarLogoCircular(Image imagem, int tamanho, int espessuraAnel) {
        int tamanhoTotal = tamanho + espessuraAnel * 2 + 4;
        BufferedImage imagemFinal = new BufferedImage(tamanhoTotal, tamanhoTotal, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graficos = imagemFinal.createGraphics();
        graficos.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graficos.setColor(COR_BORDA);
        graficos.fillOval(0, 0, tamanhoTotal - 4, tamanhoTotal - 4);
        graficos.setColor(Color.WHITE);
        graficos.fillOval(1, 1, tamanhoTotal - 6, tamanhoTotal - 6);
        graficos.drawImage(recortarImagemCircular(imagem, tamanho).getImage(), espessuraAnel + 1, espessuraAnel + 1, null);
        graficos.dispose();
        return new ImageIcon(imagemFinal);
    }

    private ImageIcon recortarImagemCircular(Image imagem, int tamanho) {
        BufferedImage imagemCircular = new BufferedImage(tamanho, tamanho, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graficosImagem = imagemCircular.createGraphics();
        graficosImagem.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graficosImagem.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        graficosImagem.fillOval(0, 0, tamanho, tamanho);
        graficosImagem.setComposite(AlphaComposite.SrcIn);
        graficosImagem.drawImage(imagem, 0, 0, tamanho, tamanho, null);
        graficosImagem.dispose();
        return new ImageIcon(imagemCircular);
    }

    private ImageIcon carregarLogo() {
        File arquivoLogo = buscarArquivoLogo(new File("src"));
        if (arquivoLogo == null) {
            arquivoLogo = buscarArquivoLogo(new File("."));
        }
        if (arquivoLogo != null) {
            return new ImageIcon(arquivoLogo.getAbsolutePath());
        }

        String[] caminhosPossiveis = {"/imagem/SevCompanyLogo.jpg", "/img/SevCompanyLogo.jpg",
                "/SevCompanyLogo.jpg"};
        for (String caminho : caminhosPossiveis) {
            URL url = getClass().getResource(caminho);
            if (url != null) {
                return new ImageIcon(url);
            }
        }
        return null;
    }

    private File buscarArquivoLogo(File pasta) {
        File[] arquivos = pasta.listFiles();
        if (arquivos == null) {
            return null;
        }
        for (File arquivo : arquivos) {
            String nome = arquivo.getName().toLowerCase();
            if (arquivo.isFile()
                    && (nome.contains("sevcompany") || nome.contains("logo"))
                    && (nome.endsWith(".jpg") || nome.endsWith(".jpeg") || nome.endsWith(".png"))) {
                return arquivo;
            }
        }
        for (File arquivo : arquivos) {
            if (arquivo.isDirectory() && !arquivo.getName().startsWith(".")
                    && !arquivo.getName().equals("out")) {
                File logoEncontrada = buscarArquivoLogo(arquivo);
                if (logoEncontrada != null) {
                    return logoEncontrada;
                }
            }
        }
        return null;
    }

    private static class CampoTextoComDica extends JTextField {
        private final String textoDica;

        CampoTextoComDica(String textoDica) {
            this.textoDica = textoDica;
        }

        @Override
        protected void paintComponent(Graphics graficos) {
            super.paintComponent(graficos);
            if (getText().isEmpty()) {
                Graphics2D graficos2D = (Graphics2D) graficos.create();
                graficos2D.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                graficos2D.setColor(COR_TEXTO_SUAVE);
                graficos2D.setFont(getFont());
                FontMetrics metricasFonte = graficos2D.getFontMetrics();
                int posicaoY = (getHeight() - metricasFonte.getHeight()) / 2 + metricasFonte.getAscent();
                graficos2D.drawString(textoDica, getInsets().left, posicaoY);
                graficos2D.dispose();
            }
        }
    }
}