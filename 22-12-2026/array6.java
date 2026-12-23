public class array6 {
    public static void main(String[] args) {
        
        int[] arr = {1,2,3,4,5};
        int k = 2;
        int n = arr.length - 1;
        int temp;
        while(k>0){
            temp = arr[0];
            for(int i=0;i<n;i++){
                arr[i]=arr[i+1];
            }
            arr[n]=temp;
            k--;
        }
        for(int num:arr){
            System.out.print(num);
        }
    }
}
