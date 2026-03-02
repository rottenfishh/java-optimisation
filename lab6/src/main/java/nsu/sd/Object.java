package nsu.sd;

import java.util.Random;

public class Object {
    int value;

    public int getValue() {
        return value;
    }

    public static Object[] fillWithRandom(int n) {
        Random rand  = new Random();
        Object[] arr = new Object[n];
        for (int i = 0; i < n; i++) {
            arr[i] = new Object();
            arr[i].value = rand.nextInt();
        }
        return arr;
    }

    public static Object[] sortObjects(Object[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i].getValue() > arr[j].getValue()) {
                    Object temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        return arr;
    }

    public static void printObjects(Object[] arr) {
        for (Object object : arr) {
            System.out.println(object.getValue());
        }
    }

    public static void main(String[] args) {
        Object o = new Object();
        Object[] objs = Object.fillWithRandom(10);
        Object.sortObjects(objs);
        Object.printObjects(objs);
    }
}
