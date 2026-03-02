#include <jni.h>
#include <strings.h>
#include <stdio.h>
#include <stdlib.h>

typedef struct OurStruct {
    int value;
} OurStruct;

void deathMethod() {
    int *p = NULL;
    *p = 5;
}

void innerMethod(int counter) {
    counter++;
    if (counter < 10) {
        innerMethod(counter);
    } else {
        deathMethod();
    }

}

JNIEXPORT void JNICALL Java_NativeClass_KillOurselvesInC
  (JNIEnv *env, jobject) {
     while (1) {
        int size = 10 * 1024 * 1024;
        jbyteArray arr = (*env)->NewByteArray(env, size);
        if (arr == NULL) {
            break;
        }
        }
  }

JNIEXPORT void JNICALL Java_NativeClass_Allocate1KB
  (JNIEnv *, jobject){
    void *kb = malloc(1024 * sizeof(char));
  }

JNIEXPORT void JNICALL Java_NativeClass_KillOurselvesInStackFrame
  (JNIEnv *, jobject) {
    innerMethod(0);
  }

JNIEXPORT jint JNICALL Java_NativeClass_lengthOfString
  (JNIEnv * env, jobject, jstring string) {
    const char *str = (*env)->GetStringUTFChars(env, string, 0);
    int len = strlen(str);
    (*env)->ReleaseStringUTFChars(env, string, str);
    return len;
  }

JNIEXPORT jstring JNICALL Java_NativeClass_evokeMethod
  (JNIEnv *env, jobject, jobject bean) {
    jclass beanClass = (*env)->GetObjectClass(env, bean);
    jmethodID methodId= (*env)->GetMethodID(env, beanClass, "printBeanName", "()Ljava/lang/String;");

    jstring result = (jstring)(*env)->CallObjectMethod(env, bean, methodId);
    return result;
  }

JNIEXPORT void JNICALL Java_NativeClass_changeObject
  (JNIEnv *env, jobject, jobject bean) {
     jclass beanClass = (*env)->GetObjectClass(env, bean);

    jfieldID nameField = (*env)->GetFieldID(env, beanClass , "name", "Ljava/lang/String;");
    jfieldID ageField = (*env)->GetFieldID(env, beanClass , "age", "I");

    jstring new_name = (*env)->NewStringUTF(env, "our C bean");
    (*env)->SetObjectField(env, bean, nameField, new_name);

    (*env)->SetIntField(env, bean, ageField, 70);
  }

JNIEXPORT jlong JNICALL Java_NativeClass_allocateStruct
  (JNIEnv *, jobject) {
    OurStruct *obj = (OurStruct*) malloc(sizeof(OurStruct));
    obj->value = 5;
    return (jlong)obj;
  }

JNIEXPORT jlong JNICALL Java_NativeClass_getValueOfStruct
  (JNIEnv *, jobject, jlong ptr){
    OurStruct* obj = (OurStruct*) ptr;
    return obj->value;
  }

JNIEXPORT void JNICALL Java_NativeClass_freeStruct
  (JNIEnv *, jobject, jlong ptr) {
    OurStruct* obj = (OurStruct*) ptr;
    free(obj);
  }