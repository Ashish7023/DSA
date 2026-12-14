package lib;

public class swap {

    /*I made this a utility function because i know moving further we will required this swap function so many time. */
    public static void arraySwap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}
