package array;

public class rotate {

    public static void LeftRotateByOne(int[] arr) {
        if (arr.length == 1) return;

        int temp = arr[0];

        for (int i = 1; i < arr.length; i++) {
            arr[i - 1] = arr[i];
        }
        arr[arr.length - 1] = temp;
    }

    public static void LeftRotateByK(int[] arr, int K) {
        for (int i = 0; i < K; i++) {
            LeftRotateByOne(arr);
        }
    }
}
