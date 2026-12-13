
import java.util.Arrays;

public class Fill {
    public static void main(String[] args) {
        int a[] = new int[10];

        Arrays.fill(a,100);

        /*for(int i=0;i<10;i++){
            System.out.println(a[i]);
        }*/

        System.out.println(Arrays.toString(a));
    }
}
