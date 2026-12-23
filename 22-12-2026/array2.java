
import java.util.Scanner;
public class array2 {
    public static void main(String[] args) {
        
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i = 0;i<arr.length;i++){
            System.out.println("Enter element");
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        for(int val: arr){
            sum = sum+val;
        }
        System.out.println("Sum is: " + sum);
        sc.close();
    }
}
