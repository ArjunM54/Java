public class pattern11 {
    public static void main(String[] args) {
        
        int n=5;
        int i;int j;

        for(i=1;i<=n;i++){
            for(j=1;j<=i;j++){
                System.out.print((i+j)%2== 0 ? 1 : 0);
            }
            System.out.println();
        }
    }
}

/*

output:
1
01
101
0101
10101

*/