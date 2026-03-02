package nau.study;

import java.util.Arrays;
import java.util.Random;

public class Task1 {
    public static void main(String[] args) {
        int n = 10;
        int[] array = new int[n];
        Random random = new Random();

        for (int i = 0; i < n; i++) {
            array[i] = random.nextInt(101) - 50;
        }

        System.out.println(Arrays.toString(array));

        int minMod = array[0];
        for (int i = 1; i < n; i++) {
            if (Math.abs(array[i]) < Math.abs(minMod)) {
                minMod = array[i];
            }
        }
        System.out.println(minMod);
    }
}