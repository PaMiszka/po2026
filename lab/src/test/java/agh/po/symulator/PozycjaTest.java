package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class PozycjaTest {
    @Test
    public void testPrzemieszczenie(){
        Pozycja pocz = new Pozycja(0.0,0.0);
        Pozycja cel = new Pozycja(3.0,4.0);
        pocz.przemiesc(0.1,10.0,cel);
        assertEquals(0.6, pocz.getX(), 0.0001);
        assertEquals(0.8, pocz.getY(), 0.0001);
    }
    @Test
    public void testPrzemiescNiePozaCel(){
        Pozycja pocz = new Pozycja(0.0,0.0);
        Pozycja cel = new Pozycja(3.0,4.0);
        pocz.przemiesc(0.1,20.0,cel);
        assertEquals(3.0, pocz.getX(), 0.0001);
        assertEquals(4.0, pocz.getY(), 0.0001);
    }
    @Test
    public void testPrzemiescBezPredk(){
        Pozycja pocz = new Pozycja(2.0,5.0);
        Pozycja cel = new Pozycja(10.0,10.0);
        pocz.przemiesc(0.1,0.0,cel);
        assertEquals(2.0, pocz.getX(), 0.0001);
        assertEquals(5.0, pocz.getY(), 0.0001);
    }

}