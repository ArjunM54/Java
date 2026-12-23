//find the duplicate elements
public class array15 {
    public static void main(String[] args) {
        
        int[] a = {1,2,3,2,4,4,6};
        int l = a.length;
        for(int i=0;i<l;i++){
            for(int j=i+1;j<l;j++){
                if(a[i]==a[j]){
                    System.out.print(a[j]+" ");
                    break;
                }
            }
        }
    }
}
