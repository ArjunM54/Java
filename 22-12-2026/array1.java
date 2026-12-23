import java.util.Scanner;
public class array1 {
    public static void main(String[] args) {
        
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i = 0;i<arr.length;i++){
            System.out.println("Enter element");
            arr[i] = sc.nextInt();
        }
        for(int val: arr){
            System.out.print(val);
        }
        sc.close();
    }
}
