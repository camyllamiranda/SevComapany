package Pck_View;

import javax.swing.*;
import java.awt.*;
import java.awt.font.TextAttribute;
import java.awt.image.BufferedImage;
import java.io.File;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class MenuView extends JFrame {
    private static final Color COR_FUNDO = new Color(247, 247, 250);
    private static final Color COR_TEXTO = new Color(24, 24, 27);
    private static final Color COR_TEXTO_SECUNDARIO = new Color(113, 113, 122);
    private static final Color COR_TEXTO_SUAVE = new Color(161, 161, 170);
    private static final Color COR_BORDA = new Color(228, 228, 231);

    private static final String NOME_FONTE = "Segoe UI";

    private final JButton btnRelatorio = criarBotaoModulo("Relatório", "Visão geral do negócio", "icone_Relatorio.png");
    private final JButton btnCadastros = criarBotaoModulo("Cadastros", "Peças, clientes, despesas e vendas", "icone_Cadastro.png");
    private final JButton btnSair = criarBotaoSair();

    public MenuView() {
        setTitle("Sev Company");
        setSize(800, 700);
        setMinimumSize(new Dimension(800, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JLabel lblLogo = new JLabel();
        ImageIcon logo = carregarLogo();
        if (logo != null) {
            lblLogo.setIcon(criarLogoCircular(logo.getImage(), 92));
        }
        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblPainelAdministrativo = new JLabel("PAINEL ADMINISTRATIVO");
        lblPainelAdministrativo.setFont(aplicarEspacamentoLetras(new Font(NOME_FONTE, Font.BOLD, 10), 0.2f));
        lblPainelAdministrativo.setForeground(COR_TEXTO_SUAVE);
        lblPainelAdministrativo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblNomeEmpresa = new JLabel("Sev Company");
        lblNomeEmpresa.setFont(new Font(NOME_FONTE, Font.BOLD, 28));
        lblNomeEmpresa.setForeground(COR_TEXTO);
        lblNomeEmpresa.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSubtitulo = new JLabel("O que você deseja gerenciar hoje?");
        lblSubtitulo.setFont(new Font(NOME_FONTE, Font.PLAIN, 13));
        lblSubtitulo.setForeground(COR_TEXTO_SECUNDARIO);
        lblSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel painelCabecalho = new JPanel();
        painelCabecalho.setLayout(new BoxLayout(painelCabecalho, BoxLayout.Y_AXIS));
        painelCabecalho.setOpaque(false);
        painelCabecalho.add(lblLogo);
        painelCabecalho.add(Box.createVerticalStrut(14));
        painelCabecalho.add(lblPainelAdministrativo);
        painelCabecalho.add(Box.createVerticalStrut(8));
        painelCabecalho.add(lblNomeEmpresa);
        painelCabecalho.add(Box.createVerticalStrut(6));
        painelCabecalho.add(lblSubtitulo);

        JPanel painelBotoes = new JPanel(new GridLayout(1, 2, 12, 12));
        painelBotoes.setOpaque(false);
        painelBotoes.add(btnRelatorio);
        painelBotoes.add(btnCadastros);

        JPanel painelCentro = new JPanel(new BorderLayout());
        painelCentro.setOpaque(false);
        painelCentro.add(painelBotoes, BorderLayout.NORTH);

        JPanel painelSair = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painelSair.setOpaque(false);
        painelSair.add(btnSair);

        JPanel painelCartao = new JPanel(new BorderLayout(0, 26));
        painelCartao.setBackground(Color.WHITE);
        painelCartao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA), BorderFactory.createEmptyBorder(64, 64, 48, 64)));
        painelCartao.setPreferredSize(new Dimension(712, 592));
        painelCartao.add(painelCabecalho, BorderLayout.NORTH);
        painelCartao.add(painelCentro, BorderLayout.CENTER);
        painelCartao.add(painelSair, BorderLayout.SOUTH);

        JPanel painelFundo = new JPanel(new GridBagLayout());
        painelFundo.setBackground(COR_FUNDO);
        painelFundo.add(painelCartao);
        add(painelFundo, BorderLayout.CENTER);

        btnRelatorio.addActionListener(evento -> new RelatorioView());
        btnCadastros.addActionListener(evento -> new CadastroView());
        btnSair.addActionListener(evento -> System.exit(0));

        setVisible(true);
    }

    private JButton criarBotaoModulo(String titulo, String descricao, String nomeIcone) {
        JButton botao = new JButton();
        botao.setLayout(new BorderLayout(10, 0));
        botao.setContentAreaFilled(false);
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        botao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA), BorderFactory.createEmptyBorder(10, 14, 10, 14)));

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

        JLabel lblIndicadorSeta = new JLabel("›");
        lblIndicadorSeta.setFont(new Font(NOME_FONTE, Font.PLAIN, 20));
        lblIndicadorSeta.setForeground(COR_TEXTO_SUAVE);

        ImageIcon icone = carregarIcone(nomeIcone, 22);
        if (icone != null) {
            botao.add(new JLabel(icone), BorderLayout.WEST);
        }
        botao.add(painelTextos, BorderLayout.CENTER);
        botao.add(lblIndicadorSeta, BorderLayout.EAST);
        botao.setPreferredSize(new Dimension(0, 64));

        return botao;
    }

    private JButton criarBotaoSair() {
        JButton botao = new JButton("Sair da conta", carregarIcone("icone_Sair.png", 16));
        botao.setIconTextGap(8);
        botao.setFont(new Font(NOME_FONTE, Font.BOLD, 13));
        botao.setForeground(COR_TEXTO_SECUNDARIO);
        botao.setContentAreaFilled(false);
        botao.setBorderPainted(false);
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return botao;
    }

    private ImageIcon criarLogoCircular(Image imagem, int tamanho) {
        int espessuraAnel = 5;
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

    private Font aplicarEspacamentoLetras(Font fonte, float espacamento) {
        Map<TextAttribute, Object> atributos = new HashMap<>();
        atributos.put(TextAttribute.TRACKING, espacamento);
        return fonte.deriveFont(atributos);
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