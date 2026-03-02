package nsu.sd;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Object obj = new Object();
        obj.value = 5;
        obj.getValue();

        EmptyFirst empty = new EmptyFirst();
        empty.EmptyMethod();
        EmptySecond emptySecond = new EmptySecond();

        Object[] arr = Object.fillWithRandom(10);
        Object.sortObjects(arr);
        Object.printObjects(arr);
    }
}