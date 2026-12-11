import java.util.Scanner;

public class matrix2 {
    public static void main(String[] args) {
        int[][] arr1 = new int[2][2];
        int i;
        int j;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the element in array1");

        for(i=0;i<2;i++){
            for(j=0;j<2;j++){
                arr1[i][j] = sc.nextInt();
            }
        }

        int[][] arr2 = new int[2][2];
        System.out.println("Enter the elemente in array2");

        for(i=0;i<2;i++){
            for(j=0;j<2;j++){
                arr2[i][j] = sc.nextInt();
            }
        }

        System.out.println("Addition of two arrays");
        int[][] arr3= new int[2][2];

        for(i=0;i<2;i++){
            for(j=0;j<2;j++){
                for(int k =0;k<2;k++){
                    arr3[i][j] = arr3[i][j]+(arr1[i][k]*arr2[k][j]);
                }
            }
        }

        System.out.println("Added matrix is: ");
        for(i=0;i<2;i++){
            for(j=0;j<2;j++){
                System.out.print(arr3[i][j]+ " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
