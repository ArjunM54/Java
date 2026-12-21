public class fibonacci {
    public static void main(String[] args) {
        int num = 20;
        System.out.print("Fibonacci series: 0, 1,");
        int c = 0;
        int a = 0;
        int b = 1;
        for(int i = 1;i<num;i++){
            c=a+b;
            System.out.print(" "+c+",");
            a = b;
            b = c;
        }
    }
}
