class Members{
    private int i = 17;
    String c = "Arjun";
    public float f = 89.5f;

    private void method1(){
        System.out.println("Roll Number: " + i);
    }
    void method2(){
        System.out.println("Name: " + c);
    }
    public void method3(){
        System.out.println("Marks: " + f);
    }
    public void method4(){
        method1();
    }
}

public class Accessspecifier {
    public static void main(String[] args) {
        Members obj = new Members();

        obj.method2();
        obj.method3();
        obj.method4();
    }
}
