public class array11 {
    public static void main(String[] args) {
        
        int a[][] = {
            {3,3,3},
            {3,3,3},
            {3,3,3}
        };
        System.out.println("ARRAY 1: ");
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }

        int b[][] = {
            {2,2,2},
            {2,2,2},
            {2,2,2}
        };
        System.out.println("ARRAY 2:");
        for(int i=0;i<b.length;i++){
            for(int j=0;j<b[i].length;j++){
                System.out.print(b[i][j]+" ");
            }
            System.out.println();
        }

        int rowA = a.length;
        int columA = a[0].length;
        //int rowB = b.length;
        int columB = b[0].length;

        if(rowA != columB){
            System.out.println("Matrix multiplication not possible!");
        }
        int result[][] = new int[rowA][columB];

        for(int i = 0; i<rowA;i++){
            for(int j = 0; j<columB;j++){
                for(int k = 0; k<columA;k++){
                    result[i][j] += a[i][k]*b[k][i];
                }
            }
        }

        System.out.println("Matrix Multiplication: ");
        for(int[] row : result){
            for(int val: row){
                System.out.print(val +" ");
            }
            System.out.println();
        }

    }
}
