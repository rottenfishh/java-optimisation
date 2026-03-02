import java.util.ArrayList;

public class lab2 {
    public static void main(String[] args) {
        Bean bean = new Bean();
        Bean bean2 = new Bean();
        Bean bean3 = new Bean();
        bean.bean = bean2;
        bean2.bean = bean3;
        bean3.bean = bean;

        for (int i = 0; i < 5; i++) {
            Thread t = new Thread(new Worker());
            t.start();
        }
        System.out.println(args.length);
        if (args.length > 0) {
            System.out.println(args[0]);
            if (args[0].equals("--kill") || args[0].equals("-k") || args[0].equals("-kill")) {
                System.out.println("killing myself");
                Thread evilT = new Thread(new EvilThread());
                evilT.start();
            }
        }
    }
}
