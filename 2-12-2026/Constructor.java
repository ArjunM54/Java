class Main{

    int a;
    byte b;
    short s;
    long l;
    boolean bo;
    float f;
    double d;
    char c;
    String st;

    public void display(){
        System.out.println(a);
        System.out.println(b);
        System.out.println(s);
        System.out.println(l);
        System.out.println(bo);
        System.out.println(f);
        System.out.println(d);
        System.out.println(c);
        System.out.println(st);
    }

}

public class Constructor {
    public static void main(String[] args){
        Main obj = new Main();
        obj.display();
    }
}
