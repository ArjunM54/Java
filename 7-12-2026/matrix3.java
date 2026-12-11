import java.util.Scanner;

public class matrix3 {
    public static void main(String[] args) {
        int[][] arr1 = new int[3][3];
        int i;
        int j;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the element in array1");

        for(i=0;i<3;i++){
            for(j=0;j<3;j++){
                arr1[i][j] = sc.nextInt();
            }
        }

        int[][] arr2 = new int[3][3];
        System.out.println("Enter the elemente in array2");

        for(i=0;i<3;i++){
            for(j=0;j<3;j++){
                arr2[i][j] = sc.nextInt();
            }
        }

        System.out.println("Addition of two arrays");
        int[][] arr3= new int[3][3];

        for(i=0;i<3;i++){
            for(j=0;j<3;j++){
                arr3[i][j] = arr1[i][j]-arr2[i][j];
            }
        }

        System.out.println("Added matrix is: ");
        for(i=0;i<3;i++){
            for(j=0;j<3;j++){
                System.out.print(arr3[i][j]+ " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
