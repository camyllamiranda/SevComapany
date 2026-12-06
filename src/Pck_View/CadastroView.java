package Pck_View;

import Pck_Control.ClienteControl;
import Pck_Control.DespesaControl;
import Pck_Control.PecaControl;
import Pck_Control.VendaControl;
import Pck_Model.ClienteModel;
import Pck_Model.PecaModel;

import javax.swing.*;
import javax.swing.plaf.basic.BasicComboBoxUI;
import java.awt.*;
import java.awt.font.TextAttribute;
import java.awt.image.BufferedImage;
import java.io.File;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CadastroView extends JFrame {
    private static final Color COR_FUNDO = new Color(247, 247, 250);
    private static final Color COR_TEXTO = new Color(24, 24, 27);
    private static final Color COR_TEXTO_SECUNDARIO = new Color(113, 113, 122);
    private static final Color COR_TEXTO_SUAVE = new Color(161, 161, 170);
    private static final Color COR_BORDA = new Color(228, 228, 231);
    private static final Color COR_ROTULO = new Color(63, 63, 70);
    private static final Color COR_DESTAQUE = new Color(219, 39, 119);

    private static final String NOME_FONTE = "Segoe UI";

    private static final DateTimeFormatter FORMATO_DATA_COM_BARRAS =
            DateTimeFormatter.ofPattern("d/M/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter FORMATO_DATA_SEM_BARRAS =
            DateTimeFormatter.ofPattern("ddMMuuuu").withResolverStyle(ResolverStyle.STRICT);

    private interface AcaoCadastro {
        void executar() throws SQLException;
    }

    private final ClienteControl clienteControl = new ClienteControl();
    private final PecaControl pecaControl = new PecaControl();
    private final DespesaControl despesaControl = new DespesaControl();
    private final VendaControl vendaControl = new VendaControl();

    private final JButton btnVoltar = new JButton("‹  Voltar");
    private final JButton btnPecas = criarBotaoOpcao("icone_Peca.png", "Peças", "Adicione itens ao catálogo");
    private final JButton btnClientes = criarBotaoOpcao("icone_Cliente.png", "Clientes", "Registre novos clientes");
    private final JButton btnDespesas = criarBotaoOpcao("icone_Despesas.png", "Despesas", "Lance novos custos");
    private final JButton btnVendas = criarBotaoOpcao("icone_Venda.png", "Vendas", "Registre uma nova venda");

    public CadastroView() {
        setTitle("Sev Company - Cadastros");
        setSize(800, 700);
        setMinimumSize(new Dimension(800, 700));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        montarTela();
        registrarEventos();
        setVisible(true);
    }

    private void montarTela() {
        JPanel painelCartao = new JPanel(new BorderLayout());
        painelCartao.setBackground(Color.WHITE);
        painelCartao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA), BorderFactory.createEmptyBorder(36, 56, 48, 56)));
        painelCartao.setPreferredSize(new Dimension(712, 592));
        painelCartao.add(montarCabecalho(), BorderLayout.NORTH);
        painelCartao.add(montarConteudo(), BorderLayout.CENTER);

        JPanel painelFundo = new JPanel(new GridBagLayout());
        painelFundo.setBackground(COR_FUNDO);
        painelFundo.add(painelCartao);
        add(painelFundo, BorderLayout.CENTER);
    }

    private void registrarEventos() {
        btnVoltar.addActionListener(evento -> dispose());
        btnPecas.addActionListener(evento -> abrirCadastroPeca());
        btnClientes.addActionListener(evento -> abrirCadastroCliente());
        btnDespesas.addActionListener(evento -> abrirCadastroDespesa());
        btnVendas.addActionListener(evento -> abrirCadastroVenda());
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
        return painelCabecalho;
    }

    private JPanel montarConteudo() {
        JLabel lblAreaCadastros = new JLabel("ÁREA DE CADASTROS");
        lblAreaCadastros.setFont(aplicarEspacamentoLetras(new Font(NOME_FONTE, Font.BOLD, 10), 0.2f));
        lblAreaCadastros.setForeground(COR_TEXTO_SUAVE);
        lblAreaCadastros.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblTitulo = new JLabel("O que deseja cadastrar?");
        lblTitulo.setFont(new Font(NOME_FONTE, Font.BOLD, 30));
        lblTitulo.setForeground(COR_TEXTO);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel painelOpcoes = new JPanel(new GridLayout(2, 2, 12, 12));
        painelOpcoes.setOpaque(false);
        painelOpcoes.add(btnPecas);
        painelOpcoes.add(btnClientes);
        painelOpcoes.add(btnDespesas);
        painelOpcoes.add(btnVendas);
        painelOpcoes.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelOpcoes.setMaximumSize(painelOpcoes.getPreferredSize());

        JPanel painelConteudo = new JPanel();
        painelConteudo.setLayout(new BoxLayout(painelConteudo, BoxLayout.Y_AXIS));
        painelConteudo.setOpaque(false);
        painelConteudo.add(lblAreaCadastros);
        painelConteudo.add(Box.createVerticalStrut(10));
        painelConteudo.add(lblTitulo);
        painelConteudo.add(Box.createVerticalStrut(40));
        painelConteudo.add(painelOpcoes);

        JPanel painelCentro = new JPanel(new GridBagLayout());
        painelCentro.setOpaque(false);
        painelCentro.add(painelConteudo);
        return painelCentro;
    }

    private JButton criarBotaoOpcao(String nomeIcone, String titulo, String descricao) {
        JButton botao = new JButton();
        botao.setLayout(new BorderLayout(12, 0));
        botao.setContentAreaFilled(false);
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(COR_BORDA), BorderFactory.createEmptyBorder(12, 16, 12, 16)));
        botao.setPreferredSize(new Dimension(300, 66));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font(NOME_FONTE, Font.BOLD, 14));
        lblTitulo.setForeground(COR_TEXTO);

        JLabel lblDescricao = new JLabel(descricao);
        lblDescricao.setFont(new Font(NOME_FONTE, Font.PLAIN, 12));
        lblDescricao.setForeground(COR_TEXTO_SECUNDARIO);

        JPanel painelTextos = new JPanel(new GridLayout(2, 1));
        painelTextos.setOpaque(false);
        painelTextos.add(lblTitulo);
        painelTextos.add(lblDescricao);

        ImageIcon icone = carregarIcone(nomeIcone, 24);
        JLabel lblIcone = icone != null ? new JLabel(icone) : new JLabel();
        lblIcone.setPreferredSize(new Dimension(24, 24));
        botao.add(lblIcone, BorderLayout.WEST);

        botao.add(painelTextos, BorderLayout.CENTER);
        JLabel lblSeta = new JLabel("›");
        lblSeta.setFont(new Font(NOME_FONTE, Font.PLAIN, 20));
        lblSeta.setForeground(COR_TEXTO_SUAVE);
        botao.add(lblSeta, BorderLayout.EAST);

        return botao;
    }

    private void abrirCadastroPeca() {
        JTextField txtNome = criarCampoTexto();
        JTextField txtMarca = criarCampoTexto();
        JComboBox<String> cbCategoria = criarCaixaSelecao(new String[]{
                "Camiseta", "Camisa", "Calça", "Bermuda", "Jaqueta", "Moletom", "Tênis", "Outro"});
        JTextField txtTamanho = criarCampoTexto();
        JTextField txtCor = criarCampoTexto();
        JComboBox<String> cbCondicao = criarCaixaSelecao(new String[]{"Nova", "Seminova", "Usada"});
        JTextField txtDataCompra = criarCampoData();
        JComboBox<String> cbSituacao = criarCaixaSelecao(new String[]{
                "COMPRADA", "EM_TRANSITO", "DISPONIVEL", "VENDIDA"});
        JTextField txtValorEuro = criarCampoTexto();
        JTextField txtCotacaoEuro = criarCampoTexto();

        FormularioCadastro formulario = new FormularioCadastro("Cadastrar peça", "Adicione um novo item ao catálogo");
        formulario.adicionarCampo("Nome", txtNome);
        formulario.adicionarCampo("Marca", txtMarca);
        formulario.adicionarCampo("Categoria", cbCategoria);
        formulario.adicionarCampo("Tamanho", txtTamanho);
        formulario.adicionarCampo("Cor", txtCor);
        formulario.adicionarCampo("Condição", cbCondicao);
        formulario.adicionarCampo("Data da compra", txtDataCompra);
        formulario.adicionarCampo("Situação", cbSituacao);
        formulario.adicionarCampo("Valor pago em €", txtValorEuro);
        formulario.adicionarCampo("Cotação do euro", txtCotacaoEuro);

        formulario.exibir("Peça cadastrada com sucesso.", () -> pecaControl.inserir(
                txtNome.getText(),
                txtMarca.getText(),
                cbCategoria.getSelectedItem().toString(),
                txtTamanho.getText(),
                txtCor.getText(),
                cbCondicao.getSelectedItem().toString(),
                lerDataDigitada(txtDataCompra),
                lerValorDecimal(txtValorEuro),
                lerValorDecimal(txtCotacaoEuro),
                cbSituacao.getSelectedItem().toString()
        ));
    }

    private void abrirCadastroCliente() {
        JTextField txtNome = criarCampoTexto();
        JTextField txtTelefone = criarCampoTexto();
        JTextField txtCpf = criarCampoTexto();
        JTextField txtCidade = criarCampoTexto();
        JComboBox<String> cbEstado = criarCaixaSelecao(new String[]{
                "", "AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA", "MT", "MS",
                "MG", "PA", "PB", "PR", "PE", "PI", "RJ", "RN", "RS", "RO", "RR", "SC",
                "SP", "SE", "TO"});

        FormularioCadastro formulario = new FormularioCadastro("Cadastrar cliente", "Registre um novo cliente");
        formulario.adicionarCampo("Nome", txtNome);
        formulario.adicionarCampo("Telefone", txtTelefone);
        formulario.adicionarCampo("CPF", txtCpf);
        formulario.adicionarCampo("Cidade", txtCidade);
        formulario.adicionarCampo("Estado", cbEstado);

        formulario.exibir("Cliente cadastrado com sucesso.", () -> clienteControl.inserir(
                txtNome.getText(),
                converterVazioParaNulo(txtTelefone.getText()),
                converterVazioParaNulo(txtCpf.getText()),
                converterVazioParaNulo(txtCidade.getText()),
                converterVazioParaNulo(cbEstado.getSelectedItem().toString())
        ));
    }

    private void abrirCadastroDespesa() {
        JTextField txtDescricao = criarCampoTexto();
        JComboBox<String> cbCategoria = criarCaixaSelecao(new String[]{
                "FRETE", "TAXA_IMPORTACAO", "EMBALAGEM", "MARKETING", "OUTROS"});
        JTextField txtDataDespesa = criarCampoData();
        JTextField txtValor = criarCampoTexto();

        FormularioCadastro formulario = new FormularioCadastro("Cadastrar despesa", "Lance um novo custo");
        formulario.adicionarCampo("Descrição", txtDescricao);
        formulario.adicionarCampo("Categoria", cbCategoria);
        formulario.adicionarCampo("Data", txtDataDespesa);
        formulario.adicionarCampo("Valor em R$", txtValor);

        formulario.exibir("Despesa cadastrada com sucesso.", () -> despesaControl.inserir(
                txtDescricao.getText(),
                cbCategoria.getSelectedItem().toString(),
                lerDataDigitada(txtDataDespesa),
                lerValorDecimal(txtValor)
        ));
    }

    private void abrirCadastroVenda() {
        ArrayList<ClienteModel> clientes;
        ArrayList<PecaModel> pecasDisponiveis = new ArrayList<>();

        try {
            clientes = clienteControl.consultar();
            for (PecaModel peca : pecaControl.consultar()) {
                if (!"VENDIDA".equals(peca.getSituacao())) {
                    pecasDisponiveis.add(peca);
                }
            }
        } catch (SQLException excecao) {
            exibirErroBancoDados(this, excecao);
            return;
        }

        if (clientes.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cadastre um cliente antes de registrar uma venda.");
            return;
        }
        if (pecasDisponiveis.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Não há peças disponíveis para venda.");
            return;
        }

        JComboBox<ClienteModel> cbCliente = criarCaixaSelecao(clientes.toArray(new ClienteModel[0]));
        JComboBox<PecaModel> cbPeca = criarCaixaSelecao(pecasDisponiveis.toArray(new PecaModel[0]));
        JTextField txtDataVenda = criarCampoData();
        JTextField txtValorVenda = criarCampoTexto();
        JComboBox<String> cbFormaPagamento = criarCaixaSelecao(new String[]{"PIX", "DINHEIRO", "CARTAO"});

        FormularioCadastro formulario = new FormularioCadastro("Cadastrar venda", "Registre uma nova venda");
        formulario.adicionarCampo("Cliente", cbCliente);
        formulario.adicionarCampo("Peça", cbPeca);
        formulario.adicionarCampo("Data da venda", txtDataVenda);
        formulario.adicionarCampo("Valor da venda em R$", txtValorVenda);
        formulario.adicionarCampo("Pagamento", cbFormaPagamento);

        formulario.exibir("Venda cadastrada com sucesso.", () -> {
            ClienteModel clienteSelecionado = (ClienteModel) cbCliente.getSelectedItem();
            PecaModel pecaSelecionada = (PecaModel) cbPeca.getSelectedItem();
            vendaControl.inserir(
                    clienteSelecionado == null ? 0 : clienteSelecionado.getCodigo(),
                    pecaSelecionada == null ? 0 : pecaSelecionada.getCodigo(),
                    lerDataDigitada(txtDataVenda),
                    lerValorDecimal(txtValorVenda),
                    cbFormaPagamento.getSelectedItem().toString()
            );
        });
    }

    private class FormularioCadastro extends JDialog {

        private final JPanel painelCampos = new JPanel(new GridLayout(0, 2, 14, 14));
        private final JButton btnCancelar = criarBotao("Cancelar", false);
        private final JButton btnCadastrar = criarBotao("Cadastrar", true);
        private AcaoCadastro acaoCadastro;
        private String mensagemSucesso;

        FormularioCadastro(String titulo, String subtitulo) {
            super(CadastroView.this, titulo, true);
            setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            setResizable(false);

            montarTela(titulo, subtitulo);
            registrarEventos();
        }

        private void montarTela(String titulo, String subtitulo) {
            JLabel lblTitulo = new JLabel(titulo);
            lblTitulo.setFont(new Font(NOME_FONTE, Font.BOLD, 18));
            lblTitulo.setForeground(COR_TEXTO);

            JLabel lblSubtitulo = new JLabel(subtitulo);
            lblSubtitulo.setFont(new Font(NOME_FONTE, Font.PLAIN, 12));
            lblSubtitulo.setForeground(COR_TEXTO_SECUNDARIO);

            JPanel painelTextos = new JPanel(new GridLayout(2, 1, 0, 2));
            painelTextos.setOpaque(false);
            painelTextos.add(lblTitulo);
            painelTextos.add(lblSubtitulo);

            painelCampos.setOpaque(false);

            JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
            painelBotoes.setOpaque(false);
            painelBotoes.add(btnCancelar);
            painelBotoes.add(btnCadastrar);

            JSeparator separador = new JSeparator();
            separador.setForeground(COR_BORDA);

            JPanel painelRodape = new JPanel(new BorderLayout(0, 18));
            painelRodape.setOpaque(false);
            painelRodape.add(separador, BorderLayout.NORTH);
            painelRodape.add(painelBotoes, BorderLayout.CENTER);

            JPanel painelConteudo = new JPanel(new BorderLayout(0, 24));
            painelConteudo.setBackground(Color.WHITE);
            painelConteudo.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COR_TEXTO_SUAVE), BorderFactory.createEmptyBorder(26, 28, 22, 28)));
            painelConteudo.add(painelTextos, BorderLayout.NORTH);
            painelConteudo.add(painelCampos, BorderLayout.CENTER);
            painelConteudo.add(painelRodape, BorderLayout.SOUTH);
            setContentPane(painelConteudo);
        }

        private void registrarEventos() {
            btnCancelar.addActionListener(evento -> dispose());
            btnCadastrar.addActionListener(evento -> confirmarCadastro());
        }

        void adicionarCampo(String rotulo, JComponent campo) {
            JLabel lblRotulo = new JLabel(rotulo);
            lblRotulo.setFont(new Font(NOME_FONTE, Font.BOLD, 12));
            lblRotulo.setForeground(COR_ROTULO);

            JPanel painelCampo = new JPanel(new BorderLayout(0, 6));
            painelCampo.setOpaque(false);
            painelCampo.add(lblRotulo, BorderLayout.NORTH);
            painelCampo.add(campo, BorderLayout.CENTER);
            painelCampos.add(painelCampo);
        }

        void exibir(String mensagemSucesso, AcaoCadastro acaoCadastro) {
            this.mensagemSucesso = mensagemSucesso;
            this.acaoCadastro = acaoCadastro;
            pack();
            setLocationRelativeTo(CadastroView.this);
            setVisible(true);
        }

        private void confirmarCadastro() {
            try {
                acaoCadastro.executar();
                JOptionPane.showMessageDialog(this, mensagemSucesso);
                dispose();
            } catch (NumberFormatException excecao) {
                JOptionPane.showMessageDialog(this, "Os valores devem ser números. Ex: 35,00");
            } catch (DateTimeParseException excecao) {
                JOptionPane.showMessageDialog(this, "Data inválida. Digite dia, mês e ano. Ex: 25/11/2026 ou 25112026");
            } catch (IllegalArgumentException excecao) {
                JOptionPane.showMessageDialog(this, excecao.getMessage());
            } catch (SQLException excecao) {
                exibirErroBancoDados(this, excecao);
            }
        }
    }

    private JTextField criarCampoTexto() {
        JTextField campo = new JTextField();
        aplicarEstiloCampo(campo, 10);
        return campo;
    }

    private <T> JComboBox<T> criarCaixaSelecao(T[] itens) {
        JComboBox<T> caixaSelecao = new JComboBox<>(itens);
        caixaSelecao.setUI(new BasicComboBoxUI());
        caixaSelecao.setBackground(Color.WHITE);
        aplicarEstiloCampo(caixaSelecao, 2);
        return caixaSelecao;
    }

    private JTextField criarCampoData() {
        JTextField txtData = criarCampoTexto();
        txtData.setToolTipText("Digite a data. Ex: 25/11/2026 ou 25112026");
        return txtData;
    }

    private void aplicarEstiloCampo(JComponent campo, int margemInterna) {
        campo.setFont(new Font(NOME_FONTE, Font.PLAIN, 13));
        campo.setForeground(COR_TEXTO);
        campo.setBackground(Color.WHITE);
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA), BorderFactory.createEmptyBorder(0, margemInterna, 0, margemInterna)));
        campo.setPreferredSize(new Dimension(220, 38));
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

    private void exibirErroBancoDados(Component janelaPai, SQLException excecao) {
        if ("45000".equals(excecao.getSQLState())) {
            JOptionPane.showMessageDialog(janelaPai, excecao.getMessage());
        } else {
            JOptionPane.showMessageDialog(janelaPai, "Erro ao acessar o banco: " + excecao.getMessage());
        }
    }

    private String converterVazioParaNulo(String texto) {
        return texto.trim().isEmpty() ? null : texto.trim();
    }

    private BigDecimal lerValorDecimal(JTextField campo) {
        String texto = campo.getText().trim();
        return texto.isEmpty() ? null : new BigDecimal(texto.replace(",", "."));
    }

    private LocalDate lerDataDigitada(JTextField txtData) {
        String textoData = txtData.getText().trim();
        if (textoData.isEmpty()) {
            return null;
        }
        if (textoData.contains("/")) {
            return LocalDate.parse(textoData, FORMATO_DATA_COM_BARRAS);
        }
        return LocalDate.parse(textoData, FORMATO_DATA_SEM_BARRAS);
    }

    private Font aplicarEspacamentoLetras(Font fonte, float espacamento) {
        Map<TextAttribute, Object> atributos = new HashMap<>();
        atributos.put(TextAttribute.TRACKING, espacamento);
        return fonte.deriveFont(atributos);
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
}