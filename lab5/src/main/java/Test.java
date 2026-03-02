public class Test {
    public int getLength(String str) {
        return str.length();
    }

    public int callMethod(Object obj) {
        return obj.getValue();
    }

    public int changeObject(Object obj) {
        obj.value = 4;
        return obj.getValue();
    }
}
