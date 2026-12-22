public class pattern17 {
    public static void main(String[] args) {
        
        int  n=5;
        int i;int j;int s;

        for(i =1;i<=n;i++){
            for(s = 1;s<=n-i;s++){
                System.out.print(" ");
            }
            int value = 1;
            for(j=1;j<=i;j++){
                System.out.print(value + " ");
                value = value*(i-j)/j;
            }
            System.out.println();
        }
    }
}


/*

output:
    1
   1 1
  1 2 1
 1 3 3 1
1 4 6 4 1

*/