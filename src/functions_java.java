import  java.util.Scanner;
public class functions_java {
    public static void main(String[] args) {
        sum();
    }


    static void sum() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number 1:");
        int num1 = sc.nextInt();
        System.out.println("enter a number 2:");
        int num2 = sc.nextInt();
        int sum = num1 + num2;
        System.out.println("sum:" + sum);
    }
}

