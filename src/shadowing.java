public class shadowing {
    static int x=20;//shadowed
    public static void main(String[] args) {
        System.out.println(x);
        int x = 60;
        System.out.println(x);
        fun();
    }
    static void fun() {
        System.out.println(x);//value would be from the main class
    }
}
