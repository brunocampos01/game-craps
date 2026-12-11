package dominiodoproblema;

import rede.AtorNetGames;

public class AtorJogador {
    AtorNetGames rede;
    protected Mesa mesa;
    protected DisplayMesa display;
    protected DisplayDados painelD;
    protected String idUsuario;
    protected String adversario;

    public AtorJogador(DisplayMesa displ, Mesa table, DisplayDados painel) {
        rede = new AtorNetGames(this);
        display = displ;
        mesa = table;
        painelD = painel;
    }

    public DisplayMesa informarJanela() {
        return display;
    }

    public String obterDadosConexao() {
        idUsuario = display.obterIdJogador();
        return display.obterIdServidor();
    }

    public int conectar() {
        if (mesa.informarConectado()) {
            return 1;      //1 - tentativa de conexao com conexao previamente estabelecida
        }

        String servidor = this.obterDadosConexao();
        if (isBlank(idUsuario) || isBlank(servidor)) {
            return 2;      //2 - tentativa de conexao falhou (dialogo cancelado ou vazio)
        }

        if (rede.conectar(servidor.trim(), idUsuario.trim())) {
            idUsuario = idUsuario.trim();
            mesa.estabelecerConectado(true);
            return 0;
        }
        return 2;
    }

    private static boolean isBlank(String valor) {
        return valor == null || valor.trim().isEmpty();
    }

    public int desconectar() {
        if (!mesa.informarConectado()) {
            return 4;
        }

        if (rede.desconectar()) {
            mesa.estabelecerConectado(false);
            return 3;   //3 - desconexao com exito
        }
        return 5;
    }

    public int iniciarPartida() {
        if (!mesa.informarEmAndamento() && mesa.informarConectado() && rede.iniciarPartida()) {
            return 6;
        }
        return 7;
    }

    public void tratarIniciarPartida(Integer posicao) {
        mesa.esvaziar();
        mesa.criarJogador(idUsuario);
        adversario = rede.informarNomeAdversario(idUsuario);
        mesa.criarJogador(adversario);
        mesa.habilitar(posicao);
        exibirEstadoInicial();
    }

    public void exibirEstadoInicial() {
        display.setTitle(idUsuario);
        display.jogador1Label.setText("" + idUsuario);
        display.jogador2Label.setText("" + adversario);
        display.apostasJogador2Label.setText("Apostas de " + idUsuario);
        display.apostasJogador1Label.setText("Apostas de " + adversario);
        display.atualizacaoStatusPartida(3);
    }

    /**
     * Envia o estado atual da mesa ao adversario. Quando o jogador acabou de lancar os dados,
     * as apostas e a rodada sao conferidas antes do envio.
     */
    public void enviarJogada() {
        // O lance eh montado depois da conferencia: se a rodada terminou, o adversario recebe
        // a mesa ja reiniciada (point 0, jogada 1), mas ainda com os dados do ultimo lance.
        mesa.conferirTodosResultados();

        Lance lance = mesa.informarJogada(
            display.apostasJogador1List.getItems(),
            display.apostasJogador2List.getItems());
        rede.enviarJogada(lance);
    }

    public void receberJogada(Lance jogada) {
        mesa.receberJogada(jogada);

        mesa.habilitarShooter();
        mesa.habilitarBotoes();

        display.notificarResultado(15);

        if (mesa.contaJogada > 1 && mesa.point != 0) {
            display.atualizacaoStatusPartida(1);
        }

        if (jogada.resultadoRodada() == Regra.CONTINUA) {
            mesa.atualizarApostasDoAdversario();
            display.pointText.setText(mesa.toStringPoint());
        }
    }
}
