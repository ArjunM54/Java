public class array12 {
    public static void main(String[] args) {
        
        int[] a = {1,2,3,5,2,1};

        System.out.println("sorted array");
        for(int i=0;i<a.length;i++){
            for(int j=0;j<i;j++){
                if(a[i]<a[j]){
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
        for(int val: a)
            System.out.print(val+ " ");

        System.out.println();
        System.out.println("Romove the duplicates from the sorted array");
        System.out.print(a[0] + " ");
        for (int i = 1; i < a.length; i++) {
            if (a[i] != a[i - 1]) { // Print only if different from previous
                System.out.print(a[i] + " ");
            }
        }

    }
}
