public class matrix4 {
    public static void main(String[] args) {
        int i;
        int j;
        int[][] arr = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };

        int top =0;
        int bottom =3;
        int left = 0;
        int right = 3;
        System.out.println("The matrix is: ");
        for(i=0;i<=3;i++){
            for(j=0;j<=3;j++){
                System.out.print(arr[i][j] +"  ");
            }
            System.out.println();
        }

        System.out.println();


        while(top<=bottom && left<=right){

            //left to right
            for(i=left;i<=right;i++){
                System.out.print(arr[top][i] + "  ");
            }
            top++;
        
            //top to bottom
            for(i=top;i<=bottom;i++){
                System.out.print(arr[i][right] + "  ");
            }
            right--;

            //right to left
            if(top<=bottom){
                for(i=right;i>=left;i--){
                    System.out.print(arr[bottom][i] + "  ");
                }
                bottom--;
            }

            //botom to top
            if(left<=right){
                for(i=bottom;i>=top;i--){
                    System.out.print(arr[i][left] + "  ");
                }
                left++;
            }
        }
    }
}
