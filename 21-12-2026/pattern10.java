public class pattern10 {
    public static void main(String[] args) {
        
        int n =5;
        int j;int i;
        int sum =0;
        for(i=0;i<n;i++){
            for(j=0;j<=i;j++){
                sum = sum+1;
                System.out.print(sum+"  ");
            }
            System.out.println();
        }
    }
}

/*

output:
1
2 3
4 5 6
7 8 9 10
11 12 13 14 15

*/