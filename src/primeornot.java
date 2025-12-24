public class primeornot {
    public static void main(String[] args) {
        int n = 9777;
        System.out.println(isprime(n));
    }

    public static boolean isprime(int n){
        if ( n == 0 || n == 1) {
            return false;
        }

        int c=2;
        while (c*c <= n) {
            if ( n % c == 0) {
                return false;
            }
            c++;
        }
        return true ;
    }
}
