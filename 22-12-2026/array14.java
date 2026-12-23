//Find the missing element.
public class array14 {
    public static void main(String[] args) {
        int arr[] = {1,2,3,5,7,10};
        int n = 10;
        int value = 1;
        int index=0;
        for (int i=1;i<=n;i++){
            if(value==arr[index]){
                index++;
                value++;
                continue;
            }
            else{
                System.out.println("missing number: "+ value);
            }
            value++;
        }
    }
}

/*

output:
missing number: 4
missing number: 6
missing number: 8
missing number: 9

*/