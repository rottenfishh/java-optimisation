public class Main {
    static {
        System.loadLibrary("native");
    }

    public static void main(String[] args) {
        NativeClass nc = new NativeClass();
        nc.Allocate1KB();
        nc.lengthOfString("baba");

        Bean bean = new Bean();
        bean.name = "Java bean";
        bean.age = 1;

        nc.evokeMethod(bean);
        nc.changeObject(bean);
        System.out.println(bean.name);

        long ptr = nc.allocateStruct();
        long value = nc.getValueOfStruct(ptr);
        System.out.println(value);
        nc.freeStruct(ptr);

        //nc.KillOurselvesInC();
        nc.KillOurselvesInStackFrame();
    }
}
