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

    public static boolean findIsSorted(int[] arr) {
        if (arr.length == 1) return true;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) {
                return false;
            }
        }
        return true;
    }

    public static void findLeader(int[] arr) {
        if (arr.length == 1) {
            System.out.println(arr[0]);
            return;
        }

        int currentLeader = arr[arr.length - 1];

        System.out.print(currentLeader + " ");

        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] > currentLeader) {
                System.out.print(arr[i] + " ");
                currentLeader = arr[i];
            }
        }
    }

    public static int findMaxDepth(int[] arr) {
        if (arr.length == 1) {
            return arr[0];
        }

        int min = 0;
        int max = 1;

        for (int i = 1; i < arr.length; i++) {
            if (arr[max] < arr[i]) {
                max = i;
            }
            if (arr[i] < arr[min] && i < max) {
                min = i;
            }
        }

        return arr[max] - arr[min];
    }
}
