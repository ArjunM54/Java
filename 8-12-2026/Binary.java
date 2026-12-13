
import java.util.Arrays;

public class Binary {
    public static void main(String[] args) {
        
        int a[] = {10,20,30,60,40,50};

        Arrays.sort(a);

        System.out.println(Arrays.toString(a));

        int result = Arrays.binarySearch(a,100);

        System.out.println(result);

    }
}
