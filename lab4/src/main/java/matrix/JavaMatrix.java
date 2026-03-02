package matrix;

public class JavaMatrix {

    public double[] multiply(double[] a, double[] b, int n) {
        double[] c = new double[n * n];

        for (int step = 0; step < n; step++) {
            for (int i = 0; i < n; i++) {

                double sum = 0.0;

                for (int j = 0; j < n; j++) {
                    sum += a[step * n + j] * b[j * n + i];
                }

                c[step * n + i] = sum;
            }
        }

        return c;
    }
}
