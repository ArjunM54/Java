import java.util.Scanner;

class printSeries{
    int x,n;

    printSeries(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter x Value: ");
        x = sc.nextInt();

        System.out.println("Enter n Value: ");
        n = sc.nextInt();

        sc.close();
    }

    void display() {
        int power = 1;
        for (int i = 1; i <= n; i++) {
            power = power*x;
            System.out.println(power);
        }
    }
}

public class series1 {
    public static void main(String[] args) {
        printSeries obj = new printSeries();
        obj.display();
    }
}
