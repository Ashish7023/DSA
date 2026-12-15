import array.*;
import java.util.*;

public class index {

    public static void main(String[] arg) {
        Scanner scan = new Scanner(System.in);

        System.out.println("===========START==============");

        System.out.print("How many no. you want to insert into the array ? ");

        int size = scan.nextInt();

        int[] arr = new int[size];

        System.out.println("Start entering your no. plz.");

        for (int i = 0; i < size; i++) {
            arr[i] = scan.nextInt();
        }

        System.out.println("Your entered array is this " + Arrays.toString(arr));

        System.out.printf("MAX IS : %d%n", find.FindMaxSub(arr));

        scan.close();
    }
}
