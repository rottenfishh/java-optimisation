public class Bean {
    int age;
    boolean alive;
    long id;
    String name;
    Bean brotherBean;
    int[] arrInts;
    long[] arrLongs;
    String[] arrStrings;
    Bean[] arrBeans;

    public String printBeanName() {
        System.out.println(this.name);
        return this.name;
    }
}
