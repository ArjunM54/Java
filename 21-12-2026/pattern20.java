public class pattern20 {
    public static void main(String[] args) {
        
        int n=5;
        int j;int i;

        for(i=0;i<n;i++){
            for(j=0;j<=i;j++){

                System.out.print((char)('A'+i));
            }
            System.out.println();
        }
    }
}

/*

output:
A
BB
CCC
DDDD
EEEEE

*/