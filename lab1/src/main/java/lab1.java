import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class lab1 {
    // максимального объема доступной памяти, объема аллоцированной памяти и объема свободной памяти
    public static void main(String[] args) throws IOException {
        FileWriter writer = null;
        try {
            writer = new FileWriter("lab1.txt");
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        Runtime runtime = Runtime.getRuntime();

        long time = System.currentTimeMillis();
        List<Bobik> bobiks = new ArrayList<Bobik>();
        long freeMem = runtime.freeMemory();
        long totalMem = runtime.totalMemory();
        long usedMem = totalMem - freeMem;

        writer.write("Memory before allocation: \n");
        writer.write("Max memory: " + runtime.maxMemory() + "\n");
        writer.write("Allocated memory: " + totalMem + "\n");
        writer.write("Free memory: " + freeMem+ "\n");
        writer.write("Used memory: " + usedMem+ "\n");
        writer.write("\n");
        writer.write("Start of allocation\n");
        long currTime;
        int steps = 0;

        while (true) {
            Bobik b = new Bobik();
            bobiks.add(b);
            steps++;

            if (steps % 5000 == 0) {
                freeMem = runtime.freeMemory();
                totalMem = runtime.totalMemory();
                usedMem = totalMem - freeMem;

                writer.write("Max memory: " + runtime.maxMemory() + "\n");
                writer.write("Allocated memory: " + totalMem + "\n");
                writer.write("Free memory: " + freeMem+ "\n");
                writer.write("Used memory: " + usedMem+ "\n");
                writer.write("\n");
            }
            writer.flush();
        }
    }
}
