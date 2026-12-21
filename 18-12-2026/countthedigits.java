public class countthedigits {
    public static void main(String args[]){
        int num = 123456789;

        int count =0;
        while(num>0){
            count++;
            num = num/10;
        }
        System.out.println(count);
    }
}
