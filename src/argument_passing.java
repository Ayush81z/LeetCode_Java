public class argument_passing {
    public static void main(String[] args) {
        int sum = sum3(20, 30);
        System.out.println("the sum is :" + sum);
    }

    static int sum3(int val1, int val2) {
        int sum = val1 + val2;
        return sum;
    }
}