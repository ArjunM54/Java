//find the second largest number
import java.util.Scanner;
class Findlarge{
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
        int largest = a[0];
        int seclargest = a[1];
        System.err.println();
        for (i=0;i<size;i++){
            if(largest < a[i]){
                seclargest = largest;
                largest = a[i];
            }
            else if(a[i]!=largest && seclargest<a[i]){
                seclargest =a[i];
            }
        }
        System.out.println("Largest in the array is: "+ largest);
        System.out.println("Second Largest in the array is: "+ seclargest);
    }
}
public class array4 {
    public static void main(String[] args) {
        Findlarge large = new Findlarge();
        large.display();
    }
}
