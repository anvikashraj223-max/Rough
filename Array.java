import java.util.*;

class Array {
    void storeDisplay() {
        int P[] = {1, 3, 5, 7, 9, 11, 13, 15, 17};
        int Q[] = {19, 21, 23, 25, 27, 29, 31};
        int R[] = new int[P.length + Q.length];

        int k = 0;
        for (int i = 0; i < P.length; i++) {
            R[k++] = P[i];
        }
        for (int i = 0; i < Q.length; i++) {
            R[k++] = Q[i];
        }

        System.out.println("Array P:");
        display(P);

        System.out.println("Array Q:");
        display(Q);

        System.out.println("Array R:");
        display(R);
    }

    void display(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Array obj = new Array();
        obj.storeDisplay();
    }
}
