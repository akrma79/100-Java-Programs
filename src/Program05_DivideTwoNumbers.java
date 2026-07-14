import java.util.*;
public class Program05_DivideTwoNumbers {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number : ");
        int a =sc.nextInt();

        System.out.print("Enter the second number : ");
        int b = sc.nextInt();

        int qoutient=a/b;

        System.out.println("Qoutient = "+qoutient);
        sc.close();
    }
}
