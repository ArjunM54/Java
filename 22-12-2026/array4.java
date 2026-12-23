import java.util.Scanner;

public class array4{
    public static void main(String[] args) {
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);


        for(int i = 0;i<arr.length;i++){
            System.out.println("Enter element");
            arr[i] = sc.nextInt();
        }


        System.out.println("The array is: ");
        for(int val: arr){
            System.out.print(val+ " ");
        }

        System.out.println();
        System.out.print("The second gratest element is: ");
        int big = arr[0];
        int secbig = arr[0];
        for(int i=0;i<arr.length;i++){
            if(big<arr[i]){
                secbig = big;
                big = arr[i];
            }
        }
        System.out.println(secbig);

        sc.close();
    }
}

/*

output:
Enter element
5
Enter element
3
Enter element
4
Enter element
8
Enter element
1
The array is: 
5 3 4 8 1 
The second gratest element is: 5

*/