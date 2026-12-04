import java.util.Scanner;
class string{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string:");
        String input=sc.nextLine();

        int vowelcount=CountVowels(input);
        String uppercase=input.toUpperCase();
        String lowercase=input.toLowerCase();
        String reversed=new StringBuilder(uppercase).reverse().toString();



        System.out.println("Number of vowels: " + vowelcount);
        System.out.println("Uppercase: " + uppercase);
        System.out.println("Lowercase: " + lowercase);
        System.out.println("Reversed: " + reversed);

        sc.close();
    }
    public static int CountVowels(String str) {
    int count = 0;
    for (int i = 0; i < str.length(); i++) {
        char ch = Character.toLowerCase(str.charAt(i));
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            count++;
        }
    }
    return count;
}

}