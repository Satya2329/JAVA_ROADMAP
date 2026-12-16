package Variables_Datatypes;

public class SwapTwoNumber {
    public static void main(String[] args) {
        //Using third Varibale
        int a = 10;
        int b = 20;

        System.out.println("Before Swapping:" + a);
        System.out.println("Before Swapping:" + b);

        int temp = a;
        a = b;
        b = temp;

        System.out.println("After Swapping:" + a);
        System.out.println("After Swapping:" + b);

        //Using Two varibale

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After Swapping:" + a);
        System.out.println("After Swapping:" + b);


        //Using XOR

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After Swapping:" + a);
        System.out.println("After Swapping:" + b);



    }
}
