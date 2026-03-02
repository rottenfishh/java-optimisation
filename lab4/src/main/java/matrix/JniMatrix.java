package matrix;

public class JniMatrix {

    static {
        System.loadLibrary("multiply");
    }

    public native double[] multiply(double[] a, double[] b, int n);
}
