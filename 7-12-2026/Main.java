import java.util.Scanner;
class Main{
  int i;
  int sum = 0;
  String name;
  int[] marks = new int[5];
  void display(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Name: ");
    name = sc.nextLine();
    System.out.println("Enter five subject marks: ");
    for(i=0;i<5;i++){
      marks[i] = sc.nextInt();
    }
    for(i=0;i<5;i++){
      sum = sum + marks[i];
    }
    System.out.println("Sum is: "+sum);
    System.out.println("Average is: "+sum/5);
    sc.close();
  }
  public static void main(String[] args){
    Main org = new Main();
    org.display();
  }
}