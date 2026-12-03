//find the sum of array
import java.util.Scanner;
class SumArray { 
    int[] a = new int[10];
    void display(){
        Scanner sc =new Scanner(System.in);
        for(int i = 0; i<5; i++){
            System.out.println("Enter element" + i +": ");
            a[i] = sc.nextInt();
        }
        sc.close();
        int sum = 0;
        int size = a.length;
        for (int i=0;i<size;i++){
            sum = sum + a[i];
        }
        System.out.println("Sum of the array is: " + sum);
    }
}
public class array3 {
    public static void main(String[] args) {
        SumArray sum = new SumArray();
        sum.display(); 
    }
}
