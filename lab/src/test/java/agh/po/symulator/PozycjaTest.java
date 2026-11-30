package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class PozycjaTest {
    @Test
    public void testPrzemieszczenie(){
        Pozycja pocz = new Pozycja(0.0,0.0);
        Pozycja cel = new Pozycja(5.0,4.0);
        pocz.przemiesc(0.1,20.0,cel);
    }

}