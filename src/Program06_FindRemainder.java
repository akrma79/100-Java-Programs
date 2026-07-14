import java.util.*;
public class Program06_FindRemainder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number : ");
        int a = sc.nextInt();

        System.out.print("Enter the second number : ");
        int b = sc.nextInt();

        int remainder = a % b;

        System.out.println("Remainder = " + remainder);
        sc.close();
    }
}

