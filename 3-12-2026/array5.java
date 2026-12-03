//find the third smallest.
import java.util.Scanner;
class FindThirdSmallest{
    int[] a = new int[10];
    void display(){
        Scanner sc =new Scanner(System.in);
        for(int i = 0; i<5; i++){
            System.out.println("Enter element" + i +": ");
            a[i] = sc.nextInt();
        }
        System.err.println();
        sc.close();
        int size = a.length;
        for (int i=0;i<size;i++){
            System.out.print(a[i] + " ");
        }
        int i;
        int smallest = a[0];
        int secsmallest = a[0];
        int thismallest = a[0];
        System.err.println();
        for (i=0;i<size;i++){
            if(smallest > a[i]){
                thismallest =secsmallest;
                secsmallest = smallest;
                smallest = a[i];
            }
            else if(a[i]!=smallest && secsmallest>a[i]){
                thismallest =secsmallest;
                secsmallest =a[i];
            }
            else if(a[i]!=secsmallest && a[i]!=smallest && a[i]<thismallest){
                thismallest =a[i];
            }
        }
        System.out.println("smallest in the array is: "+ smallest);
        System.out.println("Second smallest in the array is: "+ secsmallest);
        System.out.println("third smallest in the array is: "+ thismallest);
    }
}

public class array5 {
    public static void main(String[] args) {
        FindThirdSmallest sm =new FindThirdSmallest();
        sm.display();
    }
}
