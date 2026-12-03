import java.util.Scanner;
class Main{
    int[] a = new int[10];
    void display(){
        Scanner sc =new Scanner(System.in);
        for(int i = 0; i<5; i++){
            System.out.println("Enter element" + i +": ");
            a[i] = sc.nextInt();
        }
        sc.close();
        int size = a.length;
        for (int i=0;i<size;i++){
            System.out.print(a[i] + " ");
        }
    }
}
public class array2 {
    public static void main(String[] args) {
        Main arr = new Main();
        arr.display();
    }
}