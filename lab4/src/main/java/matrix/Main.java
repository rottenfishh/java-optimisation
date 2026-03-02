package matrix;

import java.util.Random;

public class Main {

    static double[] randomMatrix(int n) {
        Random rand = new Random();
        double[] m = new double[n * n];

        for (int i = 0; i < m.length; i++) {
            m[i] = rand.nextDouble() * 10;
        }

        return m;
    }

    public static void main(String[] args) {
        JavaMatrix java = new JavaMatrix();
        JniMatrix jni = new JniMatrix();

        int n = 1024;

        double[] a = randomMatrix(n);
        double[] b = randomMatrix(n);

        long t1 = System.currentTimeMillis();
        double[] c =java.multiply(a, b, n);
        long t2 = System.currentTimeMillis();

        System.out.println("Java time: " + (t2 - t1) + " ms");

        t1 = System.currentTimeMillis();
        double[] d = jni.multiply(a, b, n);
        t2 = System.currentTimeMillis();
        System.out.println("Jni time: " + (t2 - t1) + " ms");
    }
}
