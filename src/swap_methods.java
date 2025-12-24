import java.util.Arrays;

public class swap_methods {
    public static void main(String[] args) {
         int arr[]  = {1,3,4,45,6};
         change(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void change(int num[]) {
        num[0] = 89;
    }
}
