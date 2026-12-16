package Sem10;

import java.util.Arrays;
import java.util.Random;

public class Sem10x01 {

    public static int busquedaLineal(int[] xB, int valor) {
        for (int i = 0; i < xB.length; i++) {
            if (xB[i] == valor) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] xVector = new int[10];
        Random rdx = new Random();

        for (int i = 0; i < 10; i++) {
            xVector[i] = rdx.nextInt(9);
        }

        System.out.println(Arrays.toString(xVector));

        int[] xA = {5, 8, -5, 14, 19, 25, 1};
        System.out.println(Arrays.toString(xA));

        int x;
        x = busquedaLineal(xVector, 8);

        if (x != -1) {
            System.out.println("Encontrado en [" + x + "]");
        } else {
            System.out.println("NO Encontrado");
        }
    }
}