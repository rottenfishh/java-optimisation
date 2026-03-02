#include "matrix_JniMatrix.h"
#include <stdlib.h>

JNIEXPORT jdoubleArray JNICALL Java_matrix_JniMatrix_multiply
  (JNIEnv *env, jobject onj, jdoubleArray a, jdoubleArray b, jint n){
    jdouble *A = (*env)->GetDoubleArrayElements(env, a, NULL);
    jdouble *B = (*env)->GetDoubleArrayElements(env, b, NULL);

    jdoubleArray result = (*env)->NewDoubleArray(env, n*n);
    jdouble *C = calloc(n*n, sizeof(jdouble));

    for (int step = 0; step < n; step++)
    {
        for (int i = 0; i < n; i++)
        {
            double sum = 0.0;

            for (int j = 0; j < n; j++)
            {
                sum += A[step*n + j] * B[j*n + i];
            }

            C[step*n + i] = sum;
        }
    }

    (*env)->SetDoubleArrayRegion(env, result, 0, n*n, C);

    (*env)->ReleaseDoubleArrayElements(env, a, A, 0);
    (*env)->ReleaseDoubleArrayElements(env, b, B, 0);

    free(C);

    return result;
}
