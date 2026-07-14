import java.util.*;
public class Program03_SubtractTwoNumbers {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number : ");
        int a =sc.nextInt();

        System.out.print("Enter the second number : ");
        int b = sc.nextInt();

        int difference=a-b;

        System.out.println("Difference = "+difference);
        sc.close();
    }
}
