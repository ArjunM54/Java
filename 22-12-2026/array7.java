public class array7 {
    public static void main(String[] args) {
        
        int[] arr = {1,2,3,4,5};
        int k = 2;
        int n = arr.length - 1;
        int temp;
        while(k>0){
            temp = arr[n];
            for(int i=n;i>0;i--){
                arr[i]=arr[i-1];
            }
            arr[0]=temp;
            k--;
        }
        for(int num:arr){
            System.out.print(num);
        }
    }
}
