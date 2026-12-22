public class pattern8 {
    public static void main(String[] args) {
        
        int n=5;int i;int j;
        for(i=0;i<n;i++){
            for(j=0;j<=i;j++){
                System.out.print(j+1);
            }
            System.out.println();
        }
    }
}

/*

output:
1
12
123
1234
12345

*/
