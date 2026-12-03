// right shift based on r.
import java.util.Scanner;
class lefshifting{
    int[] a = new int[10];
    int r;
    lefshifting(int r){
        this.r = r;
        this.a[5] = a[5];
    }
    void display(){
        Scanner sc =new Scanner(System.in);
        for(int i = 0; i<5; i++){
            System.out.println("Enter element" + i +": ");
            a[i] = sc.nextInt();
        }
        System.out.println("Enter the times to shift right: ");
        r = sc.nextInt();
        sc.close();
        int size = 5;

        System.out.println("Before shifting: ");
        for (int i=0;i<size;i++){
            System.out.print(a[i] + " ");
        }

        System.out.println();

        System.out.println("---Shifting process---");

        while(r!=0){
            int temp = a[0];
            for(int i=0;i<5;i++){
                a[i]=a[i+1];
            }
            a[size-1] = temp;
            
            /*for (int i=0;i<size;i++){
            System.out.print(a[i] + " ");
            }
            System.out.println();*/
            r--;
        }

        System.out.println("After shifting: ");
        for (int i=0;i<size;i++){
            System.out.print(a[i] + " ");
        }
    }
}
public class array7 {
    public static void main(String[] args) {
        lefshifting shift= new lefshifting(2);
        shift.display();
    }
}

