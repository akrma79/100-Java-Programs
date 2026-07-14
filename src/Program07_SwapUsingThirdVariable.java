import java.util.*;
public class Program07_SwapUsingThirdVariable {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number : ");
        int a = sc.nextInt();
        System.out.print("Enter the second number : ");
        int b = sc.nextInt();

        System.out.println("Before swapping : ");
        System.out.println("First number : "+a);
        System.out.println("Second number : "+b);


        int s;

        s=a;
        a=b;
        b=s;

        System.out.println("After swapping : ");
        System.out.println("First number : "+a);
        System.out.print("Second number : "+b);


    }
}
