public class pattern13 {
    public static void main(String[] args) {
        int n=5;
        int i;int j;int s;int k;

        for(i=1;i<=n;i++){
            for(j=1;j<=i;j++){
                System.out.print("* ");
            }
            for(s=1;s<=2*(n-i);s++){
                System.out.print("  ");
            }
            for(j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for(i=n-1;i>0;i--){
            for(j=1;j<=i;j++){
                System.out.print("* ");
            }
            for(s=1;s<=2*(n-i);s++){
                System.out.print("  ");
            }
            for(k=1;k<=i;k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }   
}

/*

output:
*        *
**      **
***    ***
****  ****
**********
****  ****
***    ***
**      **
*        * 

*/