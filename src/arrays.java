import java.util.Scanner;
import java.util.Arrays;
public class arrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int r1[] = new int[5];
//        System.out.println(r1[3]);
        System.out.println("enter the elements:");
        for (int i=0;i<r1.length;i++) {
            r1[i] = scanner.nextInt();
        }
        for (int j : r1) { //enhanced for loop (for each element(j) of an array(r1) print j)
            System.out.print(j+ " ");
        }

        //tostring method
        //System.out.println(Arrays.toString(r1));


    }
}
