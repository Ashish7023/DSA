package array;

import lib.*;

public class reverse {

    public static void reverseArray(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            swap.arraySwap(arr, i, arr.length - 1 - i);
        }
    }
}
