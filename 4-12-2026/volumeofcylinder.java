import java.util.Scanner;

public class volumeofcylinder{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Prompt user for radius and height
        System.out.print("Enter the radius of the cylinder: ");
        double radius = in.nextDouble();

        System.out.print("Enter the height of the cylinder: ");
        double height = in.nextDouble();

        // Calculate volume
        double volume = Math.PI * radius * radius * height;

        // Display result
        System.out.printf("The volume of the cylinder is: %.2f cubic units\n", volume);

        // Close scanner
        in.close();
    }
}
