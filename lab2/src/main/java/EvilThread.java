import java.util.ArrayList;
import java.util.List;

public class EvilThread implements Runnable {
    public void run() {
        List<int[]> arrs = new ArrayList<>();

        while(true) {
            int[] arr = new int[10000];
            arrs.add(arr);
        }
    }
}
