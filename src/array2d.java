import java.util.Arrays;
import java.util.Scanner;
public class array2d {
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 9, 18};
        System.out.println(maxRange(arr, 1, 3));

    }
//        Scanner in = new Scanner(System.in);
//        int[][] arr = new int[2][3];
//        System.out.println("enter the array elements:");
//        for (int row = 0; row < arr.length; row++) {
//            for (int col = 0; col < arr[row].length; col++) {
//                arr[row][col] = in.nextInt();
//            }
//        }
//        for (int[] j : arr) {
//            System.out.println(Arrays.toString(j));
//        }
        static int maxRange(int[] arr, int start, int end) {
            if (start > end) {
                return -1;  }
            if (arr == null) {
                return -1;  }

            int maxVal = arr[start];
            for (int i = start; i <= end; i++) {
                if (arr[i] > maxVal) {
                    maxVal = arr[i];   }}
            return maxVal;}

        static int max(int[] arr) {
            if (arr.length == 0) {
                return -1;
            }
            int maxVal = arr[0];
            for (int i = 1; i < arr.length; i++) {
                if (arr[i] > maxVal) {
                    maxVal = arr[i];  }}
            return maxVal;
    }
}
