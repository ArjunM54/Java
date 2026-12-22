public class pattern16 {
    public static void main(String[] args) {
        int n=5;
        int i;int j;int s;

        for(i=n-1;i>=0;i--){
            for(s=1;s<=n-i-1;s++){
                System.out.print("  ");
            }
            for(j=1;j<=2*i+1;j++){
                System.out.print("* ");
            }
            System.out.println();
        }

        for(i=2;i<=n;i++){
            for(s=1;s<=n-i;s++){
                System.out.print("  ");
            }
            for(j=1;j<=2*i-1;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

/*

output:
*******
 *****
  ***
   *
  ***
 *****
*******

*/