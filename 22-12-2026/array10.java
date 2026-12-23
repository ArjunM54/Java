public class array10 {
    public static void main(String[] args) {
        
        int matrix1[][] = {
            {1,2,3,4},{1,2,3,4}
        };
        System.out.println("ARRAY 1: ");
        for(int i=0;i<matrix1.length;i++){
            for(int j=0;j<matrix1[i].length;j++){
                System.out.print(matrix1[i][j]+" ");
            }
            System.out.println();
        }

        int matrix2[][] = {
            {4,3,2,1},{4,3,2,1}
        };
        System.out.println("ARRAY 2:");
        for(int i=0;i<matrix2.length;i++){
            for(int j=0;j<matrix2[i].length;j++){
                System.out.print(matrix2[i][j]+" ");
            }
            System.out.println();
        }

        System.out.println("ARRAY Addition: ");
        int result[][] = new int[2][4];
        for(int i=0;i<2;i++){
            for(int j=0;j<4;j++){
                result[i][j] = matrix1[i][j]+matrix2[i][j];
                System.out.print(result[i][j]+" ");
            }
            System.out.println();
        }

    }
}

/*

output:
ARRAY 1: 
1 2 3 4 
1 2 3 4 
ARRAY 2:
4 3 2 1 
4 3 2 1 
ARRAY Addition: 
5 5 5 5 
5 5 5 5 

*/