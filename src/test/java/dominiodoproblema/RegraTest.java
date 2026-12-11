package dominiodoproblema;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class RegraTest {

    @Test
    public void comeOutNaturalVence() {
        assertEquals(Regra.VENCEU, new Regra().regraPrincipal(7));
        assertEquals(Regra.VENCEU, new Regra().regraPrincipal(11));
    }

    @Test
    public void comeOutCrapsPerde() {
        assertEquals(Regra.PERDEU, new Regra().regraPrincipal(2));
        assertEquals(Regra.PERDEU, new Regra().regraPrincipal(3));
        assertEquals(Regra.PERDEU, new Regra().regraPrincipal(12));
    }

    @Test
    public void comeOutDefinePoint() {
        Regra regra = new Regra();
        assertEquals(Regra.CONTINUA, regra.regraPrincipal(6));
        assertEquals(6, regra.getPoint());
    }

    @Test
    public void tirarOPointVenceEZeraPoint() {
        Regra regra = new Regra();
        regra.regraPrincipal(8);
        assertEquals(Regra.VENCEU, regra.regraPrincipal(8));
        assertEquals(0, regra.getPoint());
    }

    @Test
    public void seteDepoisDoPointPerde() {
        Regra regra = new Regra();
        regra.regraPrincipal(5);
        assertEquals(Regra.PERDEU, regra.regraPrincipal(7));
        assertEquals(0, regra.getPoint());
    }

    @Test
    public void outrosValoresDepoisDoPointMantemOPoint() {
        Regra regra = new Regra();
        regra.regraPrincipal(4);
        assertEquals(Regra.CONTINUA, regra.regraPrincipal(2));
        assertEquals(Regra.CONTINUA, regra.regraPrincipal(11));
        assertEquals(Regra.CONTINUA, regra.regraPrincipal(9));
        assertEquals(4, regra.getPoint());
    }

    @Test
    public void pointSincronizadoComAMesa() {
        Regra regra = new Regra();
        regra.definirPoint(10);
        assertEquals(Regra.VENCEU, regra.regraPrincipal(10));
    }
}
