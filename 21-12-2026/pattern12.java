public class pattern12 {
    public static void main(String[] args) {
        
        int n=5;
        int i;int j;int k;int s;

        for(i=1;i<=n;i++){
            for(s=0;s<=n-i-1;s++){
                System.out.print("  ");
            }
            for(j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            for(k=1;k<i;k++){
                System.out.print(i-k+" ");
            }
            System.out.println();
        }
    }
}

/*

output:
    1
   121
  12321
 1234321
123454321

*/