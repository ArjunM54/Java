import java.util.Scanner;

public class array5 {
    public static void main(String[] args) {
        
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);


        for(int i = 0;i<arr.length;i++){
            System.out.println("Enter element: ");
            arr[i] = sc.nextInt();
        }


        System.out.println("The original array is: ");
        for(int val: arr){
            System.out.print(val+ " ");
        }

        System.out.println();
        boolean is_sort=true;
        for(int i = 0; i < arr.length ;i++){
            if(arr[i]>arr[i+1]){
                is_sort = false;
                break;
            }
        }
        if(is_sort){
            System.out.println("The Array is sorted");
        }
        else{
            System.out.println("The array is not sorted");
        }
        sc.close();
    }
}
