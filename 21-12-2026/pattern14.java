public class pattern14 {
    public static void main(String[] args) {
        int n=3;
        int i;int j;int s;

        for(i=n;i>=1;i--){
            for(s =1;s<n-i+1;s++){
                System.out.print(" ");
            }
            for(j=1;j<=i;j++){
                if(j==1 || j==i){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        for(i=2;i<=n;i++){
            for(s=1;s<=n-i;s++){
                System.out.print(" ");
            }
            for(j=1;j<=i;j++){
                if(j==1 || j==i){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}

/*

output:
*   *
 * *
  *
 * *
*   *

*/