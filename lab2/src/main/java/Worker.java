public class Worker implements Runnable {
    Singleton singleton;
    Bean bean;
    public Worker() {
        singleton = Singleton.getInstance();
        bean = new Bean();
    }

    @Override
    public void run() {
        while(true) {
            try {
                Thread.sleep(Integer.MAX_VALUE);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
