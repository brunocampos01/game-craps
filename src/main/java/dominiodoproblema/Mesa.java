package dominiodoproblema;

import javax.swing.JOptionPane;

public class Mesa {
    protected Jogador jogador1;
    protected Jogador jogador2;
    private DisplayMesa display;
    protected boolean partidaEmAndamento;
    protected boolean conectado;
    boolean lancouDados = false; //true somente quando o jogador local acabou de lancar os dados
    protected int totalApostas = 0;
    protected int totalApostasJogador2 = 0;
    protected int saldo = 100;
    protected int contaClick = 0;
    protected int contaJogada = 1;
    protected int totalApostas4 = 0;
    protected int totalApostas5 = 0;
    protected int totalApostas6 = 0;
    protected int totalApostas8 = 0;
    protected int totalApostas9 = 0;
    protected int totalApostas10 = 0;
    protected int totalApostasCome = 0;
    protected int totalApostasDontCome = 0;
    protected int totalApostasPass = 0;
    protected int totalApostasDontPass = 0;
    protected int totalApostasField = 0;
    protected String[] apostasAdversario = new String[0];
    protected int resultadoRodada = Regra.CONTINUA;
    protected int somaDasFacesDados = 0;
    protected int faceDado1 = 0;
    protected int faceDado2 = 0;
    protected int point = 0;
    protected int vitoriasJogador1 = 0;
    protected int derrotasJogador1 = 0;
    protected int vitoriasJogador2 = 0;
    protected int derrotasJogador2 = 0;

    static final String ROTULO_4 = "(4) : ";
    static final String ROTULO_5 = "(5) : ";
    static final String ROTULO_6 = "(6) : ";
    static final String ROTULO_8 = "(8) : ";
    static final String ROTULO_9 = "(9) : ";
    static final String ROTULO_10 = "(10) : ";
    static final String ROTULO_COME = "COME: ";
    static final String ROTULO_DONT_COME = "DONT COME: ";
    static final String ROTULO_FIELD = "FIELD: ";
    static final String ROTULO_PASS = "PASS LINE: ";
    static final String ROTULO_DONT_PASS = "DONT PASS: ";

    public Mesa(DisplayMesa displ) {
        display = displ;
    }

    /** Monta o lance com o estado atual da mesa para enviar ao adversario. */
    public Lance informarJogada(String[] apostasJogador1, String[] apostasJogador2) {
        Lance lance = new Lance();
        lance.assumir(faceDado1,
            faceDado2,
            somaDasFacesDados,
            vitoriasJogador1,
            vitoriasJogador2,
            derrotasJogador1,
            derrotasJogador2,
            totalApostas,
            totalApostasJogador2,
            point,
            apostasJogador1,
            apostasJogador2,
            contaJogada,
            resultadoRodada);
        return lance;
    }

    public void esvaziar() {
        jogador1 = null;
        jogador2 = null;
        partidaEmAndamento = false;
    }

    public boolean lancouDados() {
        return lancouDados;
    }

    public void criarJogador(String idJogador) {
        if (jogador1 == null) {
            jogador1 = new Jogador(display);
            jogador1.iniciar();
            jogador1.assumirNome(idJogador);
            jogador1.daVez = true;
        } else {
            jogador2 = new Jogador(display);
            jogador2.iniciar();
            jogador2.assumirNome(idJogador);
            jogador2.daVez = false;
            display.lancarButton.setEnabled(false);
        }
    }

    public void habilitar(Integer posicao) {
        partidaEmAndamento = true;
        if (posicao != null && posicao == 1) {
            jogador1.habilitar();
            jogador2.desabilitar();
            // quem inicia a partida faz as primeiras apostas e passa a vez
            display.confirmarApostasButton.setEnabled(true);
        } else {
            jogador2.habilitar();
            jogador1.desabilitar();
            display.confirmarApostasButton.setEnabled(false);
        }
    }

    /** Atualiza a mesa com o lance enviado pelo adversario. */
    public void receberJogada(Lance jogada) {
        lancouDados = false;
        faceDado1 = jogada.informarDado1();
        faceDado2 = jogada.informarDado2();
        somaDasFacesDados = jogada.informarSomaDados();
        totalApostasJogador2 = jogada.informarTotalApostasJogador1();
        vitoriasJogador2 = jogada.informarVitoriasJogador1();
        derrotasJogador2 = jogada.informarDerrotasJogador1();
        point = jogada.informarPoint();
        contaJogada = jogada.contaJogada();
        resultadoRodada = jogada.resultadoRodada();
        String[] apostas = jogada.informarApostasJogador1();
        apostasAdversario = apostas == null ? new String[0] : apostas;

        //Atualizacao da interface
        display.totalApostasJogador2TextField.setText(" " + totalApostasJogador2 + " ficha(s)");
        display.dado1TextField.setText("" + faceDado1);
        display.dado2TextField.setText("" + faceDado2);
        display.somaDasFacesTextField.setText("" + somaDasFacesDados);
        display.vitoriasJogador2TextField.setText("  " + vitoriasJogador2);
        display.derrotasJogador2TextField.setText("  " + derrotasJogador2);
    }

    public void atualizarApostasDoAdversario() {
        display.apostasJogador2List.removeAll();
        for (String aposta : apostasAdversario) {
            display.apostasJogador2List.add(aposta);
        }
    }

    static String textoAposta(String rotulo, int fichas) {
        return rotulo + fichas + " fichas";
    }

    /** Troca o item da aposta na lista do jogador (ex.: "(4) : 1 fichas" por "(4) : 2 fichas"). */
    public void atualizarItemAposta(String rotulo, int totalAnterior, int totalAtual) {
        removerItemAposta(rotulo, totalAnterior);
        display.apostasJogador1List.add(textoAposta(rotulo, totalAtual));
    }

    private void removerItemAposta(String rotulo, int fichas) {
        if (fichas <= 0) {
            return;
        }
        String texto = textoAposta(rotulo, fichas);
        for (String item : display.apostasJogador1List.getItems()) {
            if (item.equals(texto)) {
                display.apostasJogador1List.remove(texto);
                return;
            }
        }
    }

    //limpa todas as apostas menos PASS LINE e DONT PASS LINE
    //tem que executar toda vez que for verificado uma aposta
    public void zerarApostasNaoFixas() {
        int naoFixas = totalApostas4 + totalApostas5 + totalApostas6 + totalApostas8
            + totalApostas9 + totalApostas10 + totalApostasCome + totalApostasDontCome
            + totalApostasField;

        removerItemAposta(ROTULO_4, totalApostas4);
        removerItemAposta(ROTULO_5, totalApostas5);
        removerItemAposta(ROTULO_6, totalApostas6);
        removerItemAposta(ROTULO_8, totalApostas8);
        removerItemAposta(ROTULO_9, totalApostas9);
        removerItemAposta(ROTULO_10, totalApostas10);
        removerItemAposta(ROTULO_COME, totalApostasCome);
        removerItemAposta(ROTULO_DONT_COME, totalApostasDontCome);
        removerItemAposta(ROTULO_FIELD, totalApostasField);
        totalApostas4 = 0;
        totalApostas5 = 0;
        totalApostas6 = 0;
        totalApostas8 = 0;
        totalApostas9 = 0;
        totalApostas10 = 0;
        totalApostasCome = 0;
        totalApostasDontCome = 0;
        totalApostasField = 0;

        totalApostas = Math.max(0, totalApostas - naoFixas);
        display.totalApostasJogador1TextField.setText(toStringTotalApostas());
    }

    //Clear apostas do Jogador
    public void zerarApostasJogadores() {
        display.apostasJogador1List.removeAll();
        display.apostasJogador2List.removeAll();
        display.totalApostasJogador1TextField.setText(" 0 ficha(s)");
        display.totalApostasJogador2TextField.setText(" 0 ficha(s)");
        totalApostas = 0;
        totalApostas4 = 0;
        totalApostas5 = 0;
        totalApostas6 = 0;
        totalApostas8 = 0;
        totalApostas9 = 0;
        totalApostas10 = 0;
        totalApostasCome = 0;
        totalApostasDontCome = 0;
        totalApostasPass = 0;
        totalApostasDontPass = 0;
        totalApostasField = 0;
        contaClick = 0;
        desabilitarBotoesDeApostas();
    }

    public void habilitadorJogada1() {
        display.passLineButton.setVisible(true);
        display.passLineVerticalButton.setVisible(true);
        display.dontPassButton.setVisible(true);
        display.dontPassVerticalButton.setVisible(true);
    }

    public void habilitadorJogada2() {
        display.quatroButton.setVisible(true);
        display.cincoButton.setVisible(true);
        display.seisButton.setVisible(true);
        display.oitoButton.setVisible(true);
        display.noveButton.setVisible(true);
        display.dezButton.setVisible(true);
        display.fieldButton.setVisible(true);
    }

    public void habilitadorJogada3() {
        display.comeButton.setVisible(true);
        display.dontComeButton.setVisible(true);
    }

    public void habilitarBotoes() {
        if (contaJogada == 1) {
            habilitadorJogada1();
        } else if (contaJogada == 2) {
            habilitadorJogada2();
        } else if (contaJogada >= 3) {
            habilitadorJogada3();
        }
    }

    public void desabilitarBotoesDeApostas() {
        display.quatroButton.setVisible(false);
        display.cincoButton.setVisible(false);
        display.seisButton.setVisible(false);
        display.oitoButton.setVisible(false);
        display.noveButton.setVisible(false);
        display.dezButton.setVisible(false);
        display.fieldButton.setVisible(false);
        display.comeButton.setVisible(false);
        display.dontComeButton.setVisible(false);
    }

    public void habilitarShooter() {
        display.lancarButton.setEnabled(true);
        display.confirmarApostasButton.setEnabled(false);
    }

    public void desabilitarShooter() {
        display.lancarButton.setEnabled(false);
        display.confirmarApostasButton.setEnabled(true);
    }

    /**
     * Desconta uma ficha do saldo para uma nova aposta.
     *
     * @return true se a aposta foi aceita, false se o saldo eh insuficiente
     */
    public boolean descontaSaldo() {
        if (saldo <= 0) {
            informarSaldoInsuficiente();
            return false;
        }
        --saldo;
        ++totalApostas;
        atualizarSaldoNaTela();
        display.totalApostasJogador1TextField.setText(toStringTotalApostas());
        return true;
    }

    public void informarSaldoInsuficiente() {
        display.notificarResultado(13);
    }

    private void atualizarSaldoNaTela() {
        display.saldotextField.setText(toStringSaldo() + " ficha(s)");
    }

    private void pagar(int valor, String mensagem) {
        saldo += valor;
        atualizarSaldoNaTela();
        JOptionPane.showMessageDialog(display, mensagem);
    }

    private void verificarApostaNumero(int numero, int fichas) {
        if (fichas > 0 && somaDasFacesDados == numero) {
            pagar(fichas * 2, "JOGADA\n\nGanhou: " + fichas * 2
                + " fichas \n por ter apostado " + fichas + " ficha(s) no " + numero + ".");
        }
    }

    //logica das apostas
    public void verificarApostasEm4() {
        verificarApostaNumero(4, totalApostas4);
    }

    public void verificarApostasEm5() {
        verificarApostaNumero(5, totalApostas5);
    }

    public void verificarApostasEm6() {
        verificarApostaNumero(6, totalApostas6);
    }

    public void verificarApostasEm8() {
        verificarApostaNumero(8, totalApostas8);
    }

    public void verificarApostasEm9() {
        verificarApostaNumero(9, totalApostas9);
    }

    public void verificarApostasEm10() {
        verificarApostaNumero(10, totalApostas10);
    }

    // COME simplificado (aposta de um lance): ganha com 7 ou 11
    public void verificarApostasEmCome() {
        if (totalApostasCome > 0 && (somaDasFacesDados == 7 || somaDasFacesDados == 11)) {
            pagar(totalApostasCome * 2, "JOGADA\n\nGanhou: " + totalApostasCome * 2
                + " fichas \n por ter apostado " + totalApostasCome + " ficha(s) no COME.");
        }
    }

    // DONT COME simplificado (aposta de um lance): ganha com 2 ou 3
    public void verificarApostasEmDontCome() {
        if (totalApostasDontCome > 0 && (somaDasFacesDados == 2 || somaDasFacesDados == 3)) {
            pagar(totalApostasDontCome * 2, "JOGADA\n\nGanhou: " + totalApostasDontCome * 2
                + " fichas \n por ter apostado " + totalApostasDontCome + " ficha(s) no DONT COME.");
        }
    }

    public void verificarApostaEmPassLine() {
        if (totalApostasPass > 0 && resultadoRodada == Regra.VENCEU) {
            pagar(totalApostasPass * 2, "JOGADA\n\nGanhou: " + totalApostasPass * 2
                + " fichas \n por ter apostado " + totalApostasPass + " ficha(s) no PASS LINE.");
        }
    }

    public void verificarApostaEmDontPassLine() {
        if (totalApostasDontPass > 0 && resultadoRodada == Regra.PERDEU) {
            pagar(totalApostasDontPass * 2, "JOGADA\n\nGanhou: " + totalApostasDontPass * 2
                + " fichas \n por ter apostado " + totalApostasDontPass + " ficha(s) no DONT PASS LINE.");
        }
    }

    public void verificarApostaEmField() {
        if (totalApostasField <= 0) {
            return;
        }
        if (somaDasFacesDados == 2) {
            pagar(totalApostasField * 2, "JOGADA\n\nGanhou o DOBRO do valor apostado: " + totalApostasField * 2
                + " fichas \n por ter apostado " + totalApostasField + " ficha(s) no FIELD (soma das faces = 2).");
        } else if (somaDasFacesDados == 12) {
            pagar(totalApostasField * 3, "JOGADA\n\nGanhou o TRIPLO do valor apostado: " + totalApostasField * 3
                + " fichas \n por ter apostado " + totalApostasField + " ficha(s) no FIELD (soma das faces = 12).");
        } else if (somaDasFacesDados == 3 || somaDasFacesDados == 4 || somaDasFacesDados == 9
            || somaDasFacesDados == 10 || somaDasFacesDados == 11) {
            pagar(totalApostasField, "JOGADA (teste de sorte)\nO cassino devolveu a sua aposta no valor de "
                + totalApostasField + " fichas, por ter apostado " + totalApostasField
                + " ficha(s) no FIELD (soma das faces = 3, 4, 9, 10 ou 11).");
        }
    }

    public void verificarTodasApostas() {
        verificarApostaEmPassLine();
        verificarApostaEmDontPassLine();
        verificarApostasEmCome();
        verificarApostasEmDontCome();
        verificarApostaEmField();
        verificarApostasEm4();
        verificarApostasEm5();
        verificarApostasEm6();
        verificarApostasEm8();
        verificarApostasEm9();
        verificarApostasEm10();
        zerarApostasNaoFixas();
    }

    /** Confere apostas e rodada somente quando o jogador local acabou de lancar os dados. */
    public void conferirTodosResultados() {
        if (lancouDados) {
            lancouDados = false;
            verificarTodasApostas();
            verificarRodada(resultadoRodada);
            desabilitarShooter();
        }
    }

    public void atualizarVitorias() {
        ++vitoriasJogador1;
        display.vitoriasJogador1TextField.setText("  " + vitoriasJogador1);
    }

    public void atualizarDerrotas() {
        ++derrotasJogador1;
        display.derrotasJogador1TextField.setText("  " + derrotasJogador1);
    }

    public boolean informarConectado() {
        return conectado;
    }

    public void estabelecerConectado(boolean valor) {
        conectado = valor;
    }

    public boolean informarEmAndamento() {
        return partidaEmAndamento;
    }

    public void verificarRodada(int valorRodada) {
        int resultado;
        if (valorRodada == Regra.VENCEU) {
            atualizarVitorias();
            display.atualizacaoStatusVitoria(2);
            // informa ao jogador como ele ganhou, se por natural (7 ou 11 no come-out) ou por point
            resultado = (contaJogada == 1) ? 10 : 14;
            display.notificarResultado(resultado);
            finalizarPartida();
        } else if (valorRodada == Regra.PERDEU) {
            atualizarDerrotas();
            display.atualizacaoStatusVitoria(2);
            display.notificarResultado(11);
            finalizarPartida();
        } else {    //POINT
            ++contaJogada;
            display.atualizacaoStatusVitoria(4);
            display.notificarResultado(8);
        }
    }

    public void finalizarPartida() {
        partidaEmAndamento = false;
        contaJogada = 1;
        resultadoRodada = Regra.CONTINUA;
        point = 0;
        display.dado1TextField.setText("");
        display.dado2TextField.setText("");
        display.somaDasFacesTextField.setText("");
        display.pointText.setText("");
        display.atualizacaoStatusPartida(5);
        display.atualizacaoStatusVitoria(6);
        display.notificarResultado(9);
        zerarApostasJogadores();

        if (jogador1 != null && jogador2 != null) {
            if (vitoriasJogador1 > vitoriasJogador2) {
                jogador1.assumirVencedor();
            } else if (vitoriasJogador2 > vitoriasJogador1) {
                jogador2.assumirVencedor();
            }
        }
        if (saldo <= 0) {
            JOptionPane.showMessageDialog(display, "FIM DO JOGO");
        }
    }

    //toStrings
    public String toStringTotalApostas() {
        return " " + totalApostas + " ficha(s)";
    }

    public String toStringSaldo() {
        return "" + saldo;
    }

    public String toStringSomaDasFacesDados() {
        return "" + somaDasFacesDados;
    }

    public String toStringDado1() {
        return "" + faceDado1;
    }

    public String toStringDado2() {
        return "" + faceDado2;
    }

    public String toStringPoint() {
        return "" + point;
    }
}
