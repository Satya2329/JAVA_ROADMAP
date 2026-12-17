package Input_Output;
import java.util.Scanner;
public class UserInputAddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a num:");
        int a = sc.nextInt();

        System.out.println("Enter num2:");
        int b = sc.nextInt();

        int sum = a + b;
        System.out.println("Sum is:" + sum);

        sc.close();
    }
}
