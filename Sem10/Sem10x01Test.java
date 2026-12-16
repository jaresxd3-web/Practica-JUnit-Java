
package Sem10;

import static org.junit.Assert.*;
import org.junit.Test;

public class Sem10x01Test {

    @Test
    public void testBuscarInicio() {
        int[] datos = {5, 8, 12, 14, 19};

        assertEquals(0, Sem10x01.busquedaLineal(datos, 5));
    }

    @Test
    public void testBuscarMedio() {
        int[] datos = {5, 8, 12, 14, 19};

        assertEquals(2, Sem10x01.busquedaLineal(datos, 12));
    }

    @Test
    public void testBuscarFinal() {
        int[] datos = {5, 8, 12, 14, 19};

        assertEquals(4, Sem10x01.busquedaLineal(datos, 19));
    }

    @Test
    public void testElementoNoEncontrado() {
        int[] datos = {5, 8, 12, 14, 19};

        assertEquals(-1, Sem10x01.busquedaLineal(datos, 30));
    }

    @Test
    public void testArregloVacio() {
        int[] datos = {};

        assertEquals(-1, Sem10x01.busquedaLineal(datos, 5));
    }

    @Test
    public void testElementoRepetido() {
        int[] datos = {5, 8, 12, 8, 19};

        assertEquals(1, Sem10x01.busquedaLineal(datos, 8));
    }

    @Test
    public void testNumeroNegativo() {
        int[] datos = {5, -8, 12, -14, 19};

        assertEquals(1, Sem10x01.busquedaLineal(datos, -8));
    }
}
