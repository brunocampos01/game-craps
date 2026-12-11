package rede;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import dominiodoproblema.AtorJogador;
import dominiodoproblema.Lance;
import br.ufsc.inf.leobr.cliente.Jogada;
import br.ufsc.inf.leobr.cliente.OuvidorProxy;
import br.ufsc.inf.leobr.cliente.Proxy;
import br.ufsc.inf.leobr.cliente.exception.ArquivoMultiplayerException;
import br.ufsc.inf.leobr.cliente.exception.JahConectadoException;
import br.ufsc.inf.leobr.cliente.exception.NaoConectadoException;
import br.ufsc.inf.leobr.cliente.exception.NaoJogandoException;
import br.ufsc.inf.leobr.cliente.exception.NaoPossivelConectarException;

public class AtorNetGames implements OuvidorProxy {
    protected AtorJogador interfaceGrafica;
    protected Proxy proxy;

    public AtorNetGames(AtorJogador interfaceGraf) {
        this.interfaceGrafica = interfaceGraf;
        this.proxy = Proxy.getInstance();
        proxy.addOuvinte(this);
    }

    private void exibirErro(Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(interfaceGrafica.informarJanela(), e.getMessage(),
            "Erro de rede", JOptionPane.ERROR_MESSAGE);
    }

    private void exibirMensagem(String mensagem) {
        SwingUtilities.invokeLater(() ->
            JOptionPane.showMessageDialog(interfaceGrafica.informarJanela(), mensagem));
    }

    public boolean conectar(String servidor, String nome) {
        try {
            proxy.conectar(servidor, nome);
            return true;
        } catch (JahConectadoException | NaoPossivelConectarException | ArquivoMultiplayerException e) {
            exibirErro(e);
            return false;
        }
    }

    public boolean desconectar() {
        try {
            proxy.desconectar();
            return true;
        } catch (NaoConectadoException e) {
            exibirErro(e);
            return false;
        }
    }

    public boolean iniciarPartida() {
        try {
            proxy.iniciarPartida(2);
            return true;
        } catch (NaoConectadoException e) {
            exibirErro(e);
            return false;
        }
    }

    public void enviarJogada(Lance lance) {
        try {
            proxy.enviaJogada(lance);
        } catch (NaoJogandoException e) {
            exibirErro(e);
        }
    }

    public String informarNomeAdversario(String idUsuario) {
        String aux1 = proxy.obterNomeAdversario(1);
        String aux2 = proxy.obterNomeAdversario(2);

        if (idUsuario != null && idUsuario.equals(aux1)) {
            return aux2;
        }
        return aux1;
    }

    // callbacks do NetGames chegam numa thread de rede: a interface Swing so pode ser
    // atualizada na Event Dispatch Thread
    public void receberJogada(Jogada jogada) {
        if (jogada instanceof Lance) {
            Lance estado = (Lance) jogada;
            SwingUtilities.invokeLater(() -> interfaceGrafica.receberJogada(estado));
        }
    }

    protected String getNomeJogador() {
        return proxy.getNomeJogador();
    }

    public void finalizarPartidaComErro(String message) {
        exibirMensagem("Partida finalizada com erro: " + message);
    }

    public void receberMensagem(String msg) {
        exibirMensagem(msg);
    }

    public void tratarConexaoPerdida() {
        exibirMensagem("A conexao com o servidor foi perdida.");
    }

    public void tratarPartidaNaoIniciada(String message) {
        exibirMensagem("Partida nao iniciada: " + message);
    }

    public void iniciarNovaPartida(Integer posicao) {
        SwingUtilities.invokeLater(() -> interfaceGrafica.tratarIniciarPartida(posicao));
    }
}
