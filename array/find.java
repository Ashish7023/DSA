package array;

public class find {

    public static int findLargest(int[] arr) {
        int Max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > Max) {
                Max = arr[i];
            }
        }

        return Max == Integer.MIN_VALUE ? -1 : Max;
    }

    /*Approach : we have if this list contains any second largest then the max will always have
    the one at some point of time in traverse so when we find the new max and the the current max value
    we will have at some where and then once the traversal is complete then the last leave value will be out second max. */
    public static int findSecondLargest(int[] arr) {
        if (arr.length == 1) return -1;

        int Max = Integer.MIN_VALUE;
        int Max2 = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > Max) {
                Max2 = Max;
                Max = arr[i];
            }
        }

        return Max2;
    }

    public static boolean isSorted(int[] arr) {
        if (arr.length == 1) return true;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) {
                return false;
            }
        }
        return true;
    }
}
