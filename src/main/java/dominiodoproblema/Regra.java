package dominiodoproblema;

/**
 * Regras do CRAPS para a linha PASS.
 *
 * Come-out (sem point): 7 ou 11 vence, 2, 3 ou 12 (craps) perde, qualquer outro valor vira o point.
 * Com point: tirar o point vence, tirar 7 perde, qualquer outro valor continua a rodada.
 */
public class Regra {
    public static final int VENCEU = 1;
    public static final int PERDEU = -1;
    public static final int CONTINUA = 0;

    private int point = 0;

    /**
     * @return {@link #VENCEU}, {@link #PERDEU} ou {@link #CONTINUA}
     */
    public int regraPrincipal(int total) {
        if (point == 0) {
            if (total == 7 || total == 11) {
                return VENCEU;
            }
            if (total == 2 || total == 3 || total == 12) {
                return PERDEU;
            }
            point = total;
            return CONTINUA;
        }

        if (total == point) {
            point = 0;
            return VENCEU;
        }
        if (total == 7) {
            point = 0;
            return PERDEU;
        }
        return CONTINUA;
    }

    /** Sincroniza o point com o estado compartilhado da mesa (ex.: point definido pelo adversario). */
    public void definirPoint(int point) {
        this.point = point;
    }

    public int getPoint() {
        return point;
    }

    public String toStringPoint() {
        return " " + point;
    }
}
