import java.util.*;
public class Program09_LargestOfTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number : ");
        int a = sc.nextInt();

        System.out.print("Enter the second number : ");
        int b = sc.nextInt();

        if (a > b)
            System.out.print(a + "is the largest number.");

        else if (a == b) {
            System.out.print("Both are eqal.");

        } else
            System.out.print(b+" is the largest number.");

    }
}

