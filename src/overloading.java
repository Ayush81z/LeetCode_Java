import java.util.Scanner;

public class overloading {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter the number to verify:");
        int n = in.nextInt();
        System.out.println(isPrime(n));

    }
    static boolean isPrime(int num) {
        if (num<=1) {
            return false;
        }
        int c=2;
        while(c*c <= num) {
            if (num%2==0) {
                return false;
            }
            c++;
        }
        return(c*c>num);
    }
}
