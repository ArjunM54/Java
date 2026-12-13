
import java.util.Arrays;
public class CopyOf {
    public static void main(String[] args) {
        int a[] = {1,2,3,4,5};

        int b[] = Arrays.copyOf(a,10);

        System.out.println(Arrays.toString(a));

        System.out.println(Arrays.toString(b));
    }
}
