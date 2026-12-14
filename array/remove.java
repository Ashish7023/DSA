package array;

import lib.*;

public class remove {

    public static void removeDuplicate(int[] arr) {
        if (arr.length == 1) return;

        int index = 1;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[i - 1]) {
                swap.arraySwap(arr, index, i);
                index++;
            }
        }
    }
}
