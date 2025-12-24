public class powerof2bitwise {
    public static void main(String[] args) {
        int x = 32;
        System.out.println(ispower(x));
    }

    private static boolean ispower(int x) {
        return (x & (x-1)) == 0;
    }
}
