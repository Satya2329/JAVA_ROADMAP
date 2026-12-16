package Variables_Datatypes;

public class InstanceVariable {
    public static void main(String[] args) {

        InstanceVariable iv = new InstanceVariable();
        System.out.println("Name is:" + iv.name);
        System.out.println(iv.i);
        System.out.println(iv.I);
    }
    public String name;
    public int i;
    public Integer I;
    public  InstanceVariable() {
        this.name = "Satyapriya";
    }
}
