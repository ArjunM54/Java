public class pattern18 {
    public static void main(String[] args) {
        
        int n = 4;
        int i;int j;
        int size = 2*n - 1;

        for(i=0;i<size;i++){
            for(j=0;j<size;j++){

                int top = i;
                int bottom = size-1-i;
                int left = j;
                int right = size-1-j;

                int mindist = Math.min(Math.min(top,bottom),Math.min(left,right));

                System.out.print(n-mindist+" ");
            }
            System.out.println();
        }
    }
}

/*

output:
4444444
4333334
4322234
4321234
4322234
4333334
4444444

*/