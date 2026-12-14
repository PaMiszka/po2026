package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class SilnikTest {

    @Test
    public void testUruchomIZatrzymaj() {
        Silnik silnik = new Silnik("1.6 Benzyna", 120.0, 5000.0, 6000);
        assertEquals(0, silnik.getObroty());

        silnik.uruchom();
        assertTrue(silnik.getObroty() > 0);

        silnik.zatrzymaj();
        assertEquals(0, silnik.getObroty());
    }

    @Test
    public void testZwiekszObrotyNiePrzekraczaMax() {
        Silnik silnik = new Silnik("1.6 Benzyna", 120.0, 5000.0, 1200);
        silnik.uruchom();
        silnik.zwiekszObroty();
        silnik.zwiekszObroty();

        assertEquals(1200, silnik.getObroty());
    }

    @Test
    public void testZmniejszObrotyNieSpadaPonizejZera() {
        Silnik silnik = new Silnik("1.6 Benzyna", 120.0, 5000.0, 6000);
        silnik.uruchom();
        silnik.zmniejszObroty();
        silnik.zmniejszObroty();

        assertEquals(0, silnik.getObroty());
    }
}

