import java.util.Scanner;
public class array3 {
    public static void main(String[] args) {
        
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);


        for(int i = 0;i<arr.length;i++){
            System.out.println("Enter element");
            arr[i] = sc.nextInt();
        }


        System.out.println("The original array is: ");
        for(int val: arr){
            System.out.print(val+ " ");
        }

        System.out.println();
        System.out.println("Reversed array is: ");
        int left = 0;
        int right = arr.length - 1;
        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--; 
        }
        for(int val: arr){
            System.out.print(val+ " ");
        }
        sc.close();
    }
}

/*

output:
Enter element
10
Enter element
20
Enter element
30
Enter element
40
Enter element
50
The original array is: 
10 20 30 40 50 
Reversed array is: 
50 40 30 20 10

*/