package Variables_Datatypes;

public class Explicit2 {
    public static void main(String[] args) {
        byte b = 25;

        b = (byte)(b*2);
        b = (byte)(b-5);
        b = (byte)(b+5);
        b = (byte)(b%5);

        System.out.println(b);
    }
}
