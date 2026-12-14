package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class SkrzyniaBiegowTest {

    @Test
    public void testZmianaBieguZeSprzeglem() throws BrakSprzeglaWyjatek {
        Sprzeglo sprzeglo = new Sprzeglo("Sprzeglo", 10.0, 800.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual", 40.0, 2500.0, 5, sprzeglo);

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        assertEquals(1, skrzynia.getAktBieg());

        skrzynia.zwiekszBieg();
        assertEquals(2, skrzynia.getAktBieg());

        skrzynia.zmniejszBieg();
        assertEquals(1, skrzynia.getAktBieg());
    }

    @Test
    public void testWyjatekBezWcisnietegoSprzegla() {
        Sprzeglo sprzeglo = new Sprzeglo("Sprzeglo", 10.0, 800.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual", 40.0, 2500.0, 5, sprzeglo);

        assertThrows(BrakSprzeglaWyjatek.class, () -> skrzynia.zwiekszBieg());
        assertEquals(0, skrzynia.getAktBieg());
    }

    @Test
    public void testGraniceBiegow() throws BrakSprzeglaWyjatek {
        Sprzeglo sprzeglo = new Sprzeglo("Sprzeglo", 10.0, 800.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Manual", 40.0, 2500.0, 2, sprzeglo);

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg(); // proba wyjscia ponad max (2)
        assertEquals(2, skrzynia.getAktBieg());

        skrzynia.zmniejszBieg();
        skrzynia.zmniejszBieg();
        skrzynia.zmniejszBieg(); // proba zejscia ponizej 0
        assertEquals(0, skrzynia.getAktBieg());
    }
}