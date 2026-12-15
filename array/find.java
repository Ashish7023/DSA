package array;

import java.util.*;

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

    /*Q: Max val of arr[j]-arr[i] where j>i always. */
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

    public static void findFreq(int[] arr) {
        int count = 0;

        int currentEle = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == currentEle) {
                ++count;
            } else {
                //print the fre. first
                System.out.println("Ele : " + currentEle + " = " + count);
                currentEle = arr[i];
                //reset count
                count = 1;
            }
        }
        System.out.println("Ele :" + currentEle + " = " + count);
    }

    //Q : Buy & Sell aim is to get the maximum profit.
    /*Approach : in this question the trick is that, form the current 
    index will check the next value and if the value is going down then will
    stop the profit calculate and if isn't then keep calculate the profit.*/
    public static int FindMaxProfit(int[] arr) {
        int profit = 0;

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] < arr[i + 1]) {
                profit += arr[i + 1] - arr[i];
            }
        }
        return profit;
    }

    //Q: Max Sub Array

    /*Approach : to solve this we have to calculate the pre-sum e.g. we have some sum in the middle of the traversal
    and when we are talking the new ele. then we have to think like this either this ele will increase my sum or the decrease
    my exiting sum if it's increase then i keep added into my pre-sum or if not then i'll go compare with which way is better to go alone with ele.
    or just add and then check.*/

    //Kadane's Algorithm
    public static int FindMaxSub(int[] arr) {
        int max = Integer.MIN_VALUE;

        int total = 0;

        for (int i = 0; i < arr.length; i++) {
            //finding out which option is best of us whether go alone or the added and the go.
            total = Math.max(total + arr[i], arr[i]);
            //if the total is bigger then the current max then update the max.
            max = Math.max(total, max);
        }

        return max;
    }

    public findMaxEvenOdd(int[] arr) {
        int res = 0;

        int current = 0;

        for (int i = 0; i < arr.length; i++) {
            //TODO
        }
    }
}
