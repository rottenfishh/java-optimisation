public class NativeClass {
    public native void KillOurselvesInC();
    public native void Allocate1KB();
    public native void KillOurselvesInStackFrame();
    public native int lengthOfString(String str);
    public native String evokeMethod(Object o);
    public native void changeObject(Object o);

    public native long allocateStruct();
    public native long getValueOfStruct(long ptr);
    public native void freeStruct(long ptr);
}
