public class Singleton {
    private static Singleton instance;
    private String value;

    private Singleton() {
        value = "hello";
    }

    public synchronized static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
