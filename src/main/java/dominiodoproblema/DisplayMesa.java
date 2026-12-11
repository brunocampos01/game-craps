package dominiodoproblema;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.net.URL;
import java.util.function.IntSupplier;

public class DisplayMesa extends JFrame {
    private static final long serialVersionUID = 1L;
    private static final String PATH_IMAGENS = "/imagens/";

    protected AtorJogador jogo;
    protected Mesa mesa = new Mesa(this);
    protected DisplayDados displayDados = new DisplayDados(this, mesa);
    protected JPanel jContentPane = null;
    protected Font displayFont = new Font("Monospaced", Font.BOLD, 16);


    protected JLabel imagemMesaLabel,
        dado1Label,
        dado2Label,
        maisLabel,
        igualLabel,
        vitoriasJogador1Label,
        derrotasJogador1Label,
        pointLabel,
        somaDasFacesLabel,
        saldoLabel,
        totalDeApostasLabel,
        apostasJogador1Label,
        apostasJogador2Label,
        totalDeApostasJogador1Label,
        totalDeApostasJogador2Label,
        statusLabel,
        statusVitoriaLabel,
        imagemFundoTelaLabel,
        jogador1Label,
        jogador2Label;

    protected JButton confirmarApostasButton,
        quatroButton,
        lancarButton,
        cincoButton,
        seisButton,
        oitoButton,
        noveButton,
        dezButton,
        comeButton,
        dontComeButton,
        passLineButton,
        dontPassButton,
        dontPassVerticalButton,
        passLineVerticalButton,
        fieldButton;

    protected List apostasJogador1List, apostasJogador2List;

    protected JTextField vitoriasJogador1TextField,
        derrotasJogador1TextField,
        pointText,
        saldotextField,
        dado1TextField,
        dado2TextField,
        somaDasFacesTextField,
        totalApostasJogador1TextField,
        totalApostasJogador2TextField,
        vitoriasJogador2TextField,
        derrotasJogador2TextField;

    protected JMenuBar jMenuBar1 = null;
    protected JMenu menuJogo = null;
    protected JMenuItem jMenuItem1 = null;
    protected JMenuItem jMenuItem2 = null;
    protected JMenuItem jMenuItem3 = null;
    protected JMenuItem jMenuItem4 = null;

    public DisplayMesa() throws HeadlessException {
        super();
        setIconImage(carregarImagem("dice_v1.jpg").getImage());
        initialize();
    }

    /** Carrega uma imagem do classpath, funcionando tanto na IDE quanto dentro do jar. */
    static ImageIcon carregarImagem(String nome) {
        URL url = DisplayMesa.class.getResource(PATH_IMAGENS + nome);
        if (url == null) {
            System.err.println("Imagem nao encontrada: " + PATH_IMAGENS + nome);
            return new ImageIcon();
        }
        return new ImageIcon(url);
    }

    private void initialize() {
        this.setSize(1190, 802);
        this.setContentPane(getJContentPane());
        this.setTitle("Craps");
        jogo = new AtorJogador(this, mesa, displayDados);
    }

    /**
     * Cria um botao de aposta: cada clique (mouse ou teclado) desconta uma ficha do saldo,
     * incrementa o total da aposta e atualiza a lista de apostas do jogador.
     */
    private JButton criarBotaoAposta(String nome, String icone, Rectangle bounds, String rotulo,
                                     IntSupplier totalAtual, Runnable incrementar) {
        JButton botao = new JButton(nome);
        botao.setIcon(carregarImagem(icone));
        botao.setBounds(bounds);
        botao.setVisible(false);
        botao.addActionListener(e -> {
            if (mesa.descontaSaldo()) {
                int anterior = totalAtual.getAsInt();
                incrementar.run();
                mesa.atualizarItemAposta(rotulo, anterior, totalAtual.getAsInt());
            }
        });
        return botao;
    }

    private JPanel getJContentPane() {
        if (jContentPane == null) {
            jMenuBar1 = new JMenuBar();
            jMenuBar1.add(getMenu());
            this.setJMenuBar(jMenuBar1);

            //JLabel
            imagemMesaLabel = new JLabel("");
            imagemMesaLabel.setBounds(0, 0, 728, 454);
            imagemMesaLabel.setBorder(new MatteBorder(10,
                10,
                10,
                10,
                (Color) new Color(102, 102, 51)));
            imagemMesaLabel.setIcon(carregarImagem("craps_display_708x477.png"));

            statusLabel = new JLabel("Status do jogo");
            statusLabel.setForeground(new Color(255, 255, 255));
            statusLabel.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 12));
            statusLabel.setBounds(740, 0, 408, 51);

            statusVitoriaLabel = new JLabel("");
            statusVitoriaLabel.setForeground(new Color(255, 255, 255));
            statusVitoriaLabel.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 12));
            statusVitoriaLabel.setBounds(740, 0, 408, 100);

            dado1Label = new JLabel("Dado 1");
            dado1Label.setForeground(new Color(255, 255, 255));
            dado1Label.setBounds(959, 555, 56, 16);
            dado2Label = new JLabel("Dado 2");
            dado2Label.setForeground(new Color(255, 255, 255));
            dado2Label.setBounds(1028, 555, 56, 16);

            maisLabel = new JLabel("+");
            maisLabel.setForeground(new Color(255, 255, 255));
            maisLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
            maisLabel.setBounds(995, 584, 23, 17);

            igualLabel = new JLabel("=");
            igualLabel.setForeground(new Color(255, 255, 255));
            igualLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
            igualLabel.setBounds(1054, 584, 23, 16);

            totalDeApostasLabel = new JLabel("Total de Apostas");
            totalDeApostasLabel.setBounds(504, 716, 96, 16);

            totalDeApostasJogador1Label = new JLabel("Total de Apostas");
            totalDeApostasJogador1Label.setForeground(new Color(255, 255, 255));
            totalDeApostasJogador1Label.setBounds(499, 683, 150, 16);

            vitoriasJogador1Label = new JLabel("Vitorias");
            vitoriasJogador1Label.setForeground(new Color(255, 255, 255));
            vitoriasJogador1Label.setBounds(12, 536, 56, 16);

            derrotasJogador1Label = new JLabel("Derrotas");
            derrotasJogador1Label.setForeground(new Color(255, 255, 255));
            derrotasJogador1Label.setBounds(96, 536, 65, 16);

            pointLabel = new JLabel("Point");
            pointLabel.setForeground(Color.WHITE);
            pointLabel.setBounds(197, 536, 56, 16);
            somaDasFacesLabel = new JLabel("soma das faces");
            somaDasFacesLabel.setBounds(1090, 555, 99, 16);

            saldoLabel = new JLabel("Saldo");
            saldoLabel.setForeground(new Color(255, 255, 255));
            saldoLabel.setBounds(340, 683, 56, 16);

            totalDeApostasJogador2Label = new JLabel("Total de Apostas");
            totalDeApostasJogador2Label.setForeground(new Color(255, 255, 255));
            totalDeApostasJogador2Label.setBounds(710, 683, 120, 16);

            apostasJogador2Label = new JLabel("Apostas jogador 1");
            apostasJogador2Label.setForeground(new Color(255, 255, 255));
            apostasJogador2Label.setBounds(484, 536, 147, 16);

            apostasJogador1Label = new JLabel("Apostas jogador 2");
            apostasJogador1Label.setForeground(new Color(255, 255, 255));
            apostasJogador1Label.setBounds(689, 536, 154, 16);

            jogador1Label = new JLabel("Jogador 1");
            jogador1Label.setFont(new Font("Tahoma", Font.BOLD, 15));
            jogador1Label.setForeground(Color.WHITE);
            jogador1Label.setBounds(41, 502, 120, 24);

            jogador2Label = new JLabel("Jogador 2");
            jogador2Label.setForeground(Color.WHITE);
            jogador2Label.setFont(new Font("Tahoma", Font.BOLD, 15));
            jogador2Label.setBounds(41, 607, 120, 18);

            displayDados.setBounds(740, 82, 408, 282);

            //List
            this.apostasJogador1List = new List();
            this.apostasJogador1List.setMultipleSelections(true);
            this.apostasJogador1List.setBounds(474, 555, 164, 125);

            this.apostasJogador2List = new List();
            this.apostasJogador2List.setMultipleSelections(true);
            this.apostasJogador2List.setBounds(689, 555, 164, 125);

            //BUTTONS
            //lancarDados
            lancarButton = new JButton("Lancar dados e confirmar apostas");
            lancarButton.setSelectedIcon(carregarImagem("dice_v1.jpg"));
            lancarButton.addActionListener(e -> {
                if (!displayDados.diceAreRolling()) {
                    mesa.lancouDados = true;
                    displayDados.rollDice();
                }
            });
            lancarButton.setBounds(740, 396, 408, 58);
            lancarButton.setFont(new Font("Tahoma", Font.BOLD, 16));
            lancarButton.setEnabled(false);   // habilitado quando for a vez do jogador

            //confirmar apostas
            confirmarApostasButton = new JButton("Confirmar Apostas");
            confirmarApostasButton.setBounds(184, 467, 331, 42);
            confirmarApostasButton.setFont(new Font("Tahoma", Font.BOLD, 16));
            confirmarApostasButton.setEnabled(false);   // habilitado quando a partida inicia
            confirmarApostasButton.addActionListener(e -> {
                statusLabel.setText("Partida em andamento");
                mesa.lancouDados = false;
                confirmarApostasButton.setEnabled(false);
                jogo.enviarJogada();
            });

            //APOSTAS
            quatroButton = criarBotaoAposta("quatroButton", "four_v1.png", new Rectangle(252, 71, 56, 70),
                Mesa.ROTULO_4, () -> mesa.totalApostas4, () -> ++mesa.totalApostas4);
            cincoButton = criarBotaoAposta("cincoButton", "five_v1.png", new Rectangle(329, 71, 56, 70),
                Mesa.ROTULO_5, () -> mesa.totalApostas5, () -> ++mesa.totalApostas5);
            seisButton = criarBotaoAposta("seisButton", "six_v1.png", new Rectangle(404, 71, 65, 70),
                Mesa.ROTULO_6, () -> mesa.totalApostas6, () -> ++mesa.totalApostas6);
            oitoButton = criarBotaoAposta("oitoButton", "eight_v1.png", new Rectangle(495, 71, 55, 70),
                Mesa.ROTULO_8, () -> mesa.totalApostas8, () -> ++mesa.totalApostas8);
            noveButton = criarBotaoAposta("noveButton", "nine_v1.png", new Rectangle(562, 71, 67, 70),
                Mesa.ROTULO_9, () -> mesa.totalApostas9, () -> ++mesa.totalApostas9);
            dezButton = criarBotaoAposta("dezButton", "ten_v1.png", new Rectangle(640, 71, 65, 70),
                Mesa.ROTULO_10, () -> mesa.totalApostas10, () -> ++mesa.totalApostas10);

            //PASS LINE e DONT PASS (disponiveis desde a primeira jogada)
            passLineButton = criarBotaoAposta("passLineButton", "pass_line_horizontal_v1.png",
                new Rectangle(176, 396, 453, 42),
                Mesa.ROTULO_PASS, () -> mesa.totalApostasPass, () -> ++mesa.totalApostasPass);
            passLineVerticalButton = criarBotaoAposta("passLineVerticalButton", "pass_line_vertical_v1.png",
                new Rectangle(75, 101, 34, 205),
                Mesa.ROTULO_PASS, () -> mesa.totalApostasPass, () -> ++mesa.totalApostasPass);
            dontPassVerticalButton = criarBotaoAposta("dontPassVerticalButton", "dont_pass_bar_vertical.png",
                new Rectangle(121, 55, 34, 138),
                Mesa.ROTULO_DONT_PASS, () -> mesa.totalApostasDontPass, () -> ++mesa.totalApostasDontPass);
            dontPassButton = criarBotaoAposta("dontPassButton", "dont_pass_bar_v1.png",
                new Rectangle(259, 345, 307, 38),
                Mesa.ROTULO_DONT_PASS, () -> mesa.totalApostasDontPass, () -> ++mesa.totalApostasDontPass);
            passLineButton.setVisible(true);
            passLineVerticalButton.setVisible(true);
            dontPassVerticalButton.setVisible(true);
            dontPassButton.setVisible(true);

            //COME, DONT COME e FIELD
            comeButton = criarBotaoAposta("comeButton", "come_v1.png", new Rectangle(207, 164, 424, 79),
                Mesa.ROTULO_COME, () -> mesa.totalApostasCome, () -> ++mesa.totalApostasCome);
            dontComeButton = criarBotaoAposta("dontComeButton", "dont_come_v1.png", new Rectangle(167, 34, 73, 107),
                Mesa.ROTULO_DONT_COME, () -> mesa.totalApostasDontCome, () -> ++mesa.totalApostasDontCome);
            fieldButton = criarBotaoAposta("", "field_v1.png", new Rectangle(240, 256, 366, 76),
                Mesa.ROTULO_FIELD, () -> mesa.totalApostasField, () -> ++mesa.totalApostasField);
            //TextField
            vitoriasJogador1TextField = new JTextField("  0");
            vitoriasJogador1TextField.setBounds(12, 555, 67, 33);
            vitoriasJogador1TextField.setFont(displayFont);
            vitoriasJogador1TextField.setEditable(false);
            vitoriasJogador1TextField.setBackground(Color.WHITE);

            derrotasJogador1TextField = new JTextField("  0");
            derrotasJogador1TextField.setBounds(85, 555, 67, 33);
            derrotasJogador1TextField.setFont(displayFont);
            derrotasJogador1TextField.setEditable(false);
            derrotasJogador1TextField.setBackground(Color.WHITE);

            derrotasJogador2TextField = new JTextField("  0");
            derrotasJogador2TextField.setBounds(85, 658, 67, 33);
            derrotasJogador2TextField.setFont(displayFont);
            derrotasJogador2TextField.setEditable(false);
            derrotasJogador2TextField.setBackground(Color.WHITE);

            vitoriasJogador2TextField = new JTextField("  0");
            vitoriasJogador2TextField.setBounds(12, 658, 67, 33);
            vitoriasJogador2TextField.setFont(displayFont);
            vitoriasJogador2TextField.setEditable(false);
            vitoriasJogador2TextField.setBackground(Color.WHITE);

            pointText = new JTextField(" 0");
            pointText.setBounds(186, 555, 67, 132);
            pointText.setFont(new Font("Monospaced", Font.BOLD, 18));
            pointText.setEditable(false);
            pointText.setBackground(Color.WHITE);

            //saldo
            saldotextField = new JTextField("" + mesa.saldo + " ficha(s)");
            saldotextField.setFont(new Font("Tahoma", Font.BOLD, 13));
            saldotextField.setBounds(316, 701, 91, 22);
            saldotextField.setEditable(false);

            //totalDaAposta
            totalApostasJogador1TextField = new JTextField(mesa.toStringTotalApostas());
            totalApostasJogador1TextField.setBounds(499, 701, 97, 22);
            totalApostasJogador1TextField.setEditable(false);

            totalApostasJogador2TextField = new JTextField(" " + mesa.totalApostasJogador2 + " ficha(s)");
            totalApostasJogador2TextField.setBounds(710, 701, 99, 22);
            totalApostasJogador2TextField.setEditable(false);

            dado1TextField = new JTextField("0");
            dado1TextField.setBounds(969, 584, 13, 24);
            dado1TextField.setEditable(false);

            dado2TextField = new JTextField("0");
            dado2TextField.setBounds(1030, 584, 13, 24);
            dado2TextField.setEditable(false);

            somaDasFacesTextField = new JTextField("0");
            somaDasFacesTextField.setBounds(1083, 584, 34, 24);
            somaDasFacesTextField.setEditable(false);

            //Panel para lancar dados
            jContentPane = new JPanel();
            jContentPane.setLayout(null);

            //Adicionar os componentes na janela
            jContentPane.add(displayDados, null);
            jContentPane.add(imagemMesaLabel, null);
            jContentPane.add(dado1Label, null);
            jContentPane.add(dado2Label, null);
            jContentPane.add(maisLabel, null);
            jContentPane.add(igualLabel, null);
            jContentPane.add(vitoriasJogador1Label, null);
            jContentPane.add(derrotasJogador1Label, null);
            jContentPane.add(pointLabel, null);
            jContentPane.add(saldoLabel, null);
            jContentPane.add(totalDeApostasJogador2Label, null);
            jContentPane.add(totalDeApostasJogador1Label, null);
            jContentPane.add(apostasJogador1Label, null);
            jContentPane.add(apostasJogador2Label, null);
            jContentPane.add(statusLabel, null);
            jContentPane.add(statusVitoriaLabel, null);
            jContentPane.add(jogador1Label);
            jContentPane.add(jogador2Label);
            jContentPane.add(vitoriasJogador1TextField, null);
            jContentPane.add(derrotasJogador1TextField, null);
            jContentPane.add(vitoriasJogador2TextField, null);
            jContentPane.add(derrotasJogador2TextField, null);
            jContentPane.add(pointText, null);
            jContentPane.add(saldotextField, null);
            jContentPane.add(dado1TextField, null);
            jContentPane.add(dado2TextField, null);
            jContentPane.add(somaDasFacesTextField, null);
            jContentPane.add(totalApostasJogador1TextField, null);
            jContentPane.add(totalApostasJogador2TextField, null);

            jContentPane.add(apostasJogador1List, null);
            jContentPane.add(apostasJogador2List, null);

            jContentPane.add(lancarButton, null);
            jContentPane.add(confirmarApostasButton, null);
            jContentPane.add(quatroButton, null);
            jContentPane.add(cincoButton, null);
            jContentPane.add(seisButton, null);
            jContentPane.add(oitoButton, null);
            jContentPane.add(noveButton, null);
            jContentPane.add(dezButton, null);
            jContentPane.add(comeButton, null);
            jContentPane.add(dontComeButton, null);
            jContentPane.add(dontPassButton, null);
            jContentPane.add(dontPassVerticalButton, null);
            jContentPane.add(passLineButton, null);
            jContentPane.add(passLineVerticalButton);
            jContentPane.add(fieldButton, null);

            imagemFundoTelaLabel = new JLabel("");
            imagemFundoTelaLabel.setIcon(carregarImagem("fundo_verde.png"));
            imagemFundoTelaLabel.setBounds(0, -318, 1197, 1360);
            jContentPane.add(imagemFundoTelaLabel);

            //inicializa com botoes desabilitados e somente com apostas válidas p a primeira rodada
            mesa.desabilitarBotoesDeApostas();
        }
        return jContentPane;
    }

    // menus
    private JMenu getMenu() {
        if (menuJogo == null) {
            menuJogo = new JMenu();
            menuJogo.setText("Menu");
            menuJogo.setBounds(new Rectangle(1, 0, 57, 21));

            menuJogo.add(getJMenuItem1());
            menuJogo.add(getJMenuItem2());
            menuJogo.add(getJMenuItem3());
        }
        return menuJogo;
    }

    private JMenuItem getJMenuItem1() {
        if (jMenuItem1 == null) {
            jMenuItem1 = new JMenuItem();
            jMenuItem1.setText("iniciar nova Rodada");
            jMenuItem1.addActionListener(e -> iniciarPartida());
        }
        return jMenuItem1;
    }

    private JMenuItem getJMenuItem2() {
        if (jMenuItem2 == null) {
            jMenuItem2 = new JMenuItem();
            jMenuItem2.setText("conectar");
            jMenuItem2.addActionListener(e -> conectar());
        }
        return jMenuItem2;
    }

    private JMenuItem getJMenuItem3() {
        if (jMenuItem3 == null) {
            jMenuItem3 = new JMenuItem();
            jMenuItem3.setText("desconectar");
            jMenuItem3.addActionListener(e -> desconectar());
        }
        return jMenuItem3;
    }

    //depois do lancamento, este metodo eh invocado
    public void update(int result, int point, int totalSomaDados, int dado1, int dado2) {
        mesa.resultadoRodada = result;
        mesa.point = point;
        mesa.faceDado1 = dado1;
        mesa.faceDado2 = dado2;
        mesa.somaDasFacesDados = totalSomaDados;

        dado1TextField.setText(mesa.toStringDado1());
        dado2TextField.setText(mesa.toStringDado2());
        somaDasFacesTextField.setText(mesa.toStringSomaDasFacesDados());
        pointText.setText("" + point);
        ++mesa.contaClick;

        jogo.enviarJogada();
    }


    public void conectar() {
        jContentPane.setVisible(true);
        int resultado = jogo.conectar();
        this.notificarResultado(resultado);
    }

    public void desconectar() {
        int resultado = jogo.desconectar();
        this.notificarResultado(resultado);
    }

    public void iniciarPartida() {
        jContentPane.setVisible(true);
        int resultado = jogo.iniciarPartida();
        this.notificarResultado(resultado);
    }

    public String obterIdJogador() {
        return JOptionPane.showInputDialog(this, "Insira o nome do jogador");
    }

    public String obterIdServidor() {
        return JOptionPane.showInputDialog(this, "Insira o endereço do servidor", "localhost");
    }

    public void notificarResultado(int codigo) {
        switch (codigo) {
            case 0:
                JOptionPane.showMessageDialog(this, "Conexão efetuada com exito");
                break;
            case 1:
                JOptionPane.showMessageDialog(this, "Tentativa de conexão com conexão previamente estabelecida");
                break;
            case 2:
                JOptionPane.showMessageDialog(this, "Tentativa de conexao falhou");
                break;
            case 3:
                JOptionPane.showMessageDialog(this, "Desconexão efetuada com exito");
                break;
            case 4:
                JOptionPane.showMessageDialog(this, "Tentativa de desconexao sem conexao previamente estabelecida");
                break;
            case 5:
                JOptionPane.showMessageDialog(this, "Tentativa de desconexao falhou");
                break;
            case 6:
                JOptionPane.showMessageDialog(this, "Solicitação de inicio procedida com êxito");
                break;
            case 7:
                JOptionPane.showMessageDialog(this, "Tentativa de inicio sem conexao previamente estabelecida");
                break;
            case 8:
                JOptionPane.showMessageDialog(this, "continue");
                break;
            case 9:
                JOptionPane.showMessageDialog(this, "Rodada encerrada");
                break;
            case 10:
                JOptionPane.showMessageDialog(this, "\nRODADA:\n\nVc venceu a RODADA \nSoma dos dados = " + mesa.somaDasFacesDados);
                break;
            case 11:
                JOptionPane.showMessageDialog(this, "\nRODADA:\n\nVc perdeu a RODADA :(\nSoma dos dados = " + mesa.somaDasFacesDados);
                break;
            case 12:
                JOptionPane.showMessageDialog(this, "\nRODADA:\n\nAguarde seu adversário apostar \n:|");
                break;
            case 13:
                JOptionPane.showMessageDialog(this, "\nRODADA:\n\nSaldo infucifiente. \n:p");
                break;
            case 14:
                JOptionPane.showMessageDialog(this, "\nRODADA:\n\nVc venceu por ter tirado o POINT (" + mesa.somaDasFacesDados + ")");
                break;
            case 15:
                JOptionPane.showMessageDialog(this, "" + jogo.idUsuario + ", sua vez de apostar e lancar dados.\n\n              BOA SORTE !");
                break;
        }
    }

    public void atualizacaoStatusPartida(int codigo) {
        switch (codigo) {
            case 1:
                statusLabel.setText(" Rodada em andamento");
                break;
            case 3:
                statusLabel.setText(" Rodada em andamento| jogada: " + mesa.contaJogada);
                break;
            case 5:
                statusLabel.setText("Rodada encerrada.");
                break;
        }
    }

    public void atualizacaoStatusVitoria(int codigo) {
        switch (codigo) {
            case 2:
                statusVitoriaLabel.setText("");
                break;
            case 4:
                statusVitoriaLabel.setText("Vc ganha a RODADA se tirar o POINT antes de um 7");
                break;
            case 6:
                statusVitoriaLabel.setText("Aguarde seu adversário jogar.");
                break;
        }
    }
}
