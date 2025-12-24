public class scoping {

    public static void main(String[] args) {
       int a = 10;
       int b= 20;
        {
            a= 30;
            System.out.println(a);
            int c=25;
        }
        System.out.println(/*c*/);
    }

}
