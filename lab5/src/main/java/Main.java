public class Main {
    public static void main(String[] args) {
        Object obj = new Object();
        Test test = new Test();
        test.callMethod(obj);
        test.changeObject(obj);
        test.getLength("bbaba");
    }
}
