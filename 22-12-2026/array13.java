//Move all zeros to the end
public class array13 {
    public static void main(String[] args) {
        
        int[] a = {1,2,0,3,0,4};
        int index = 0;
        for(int i=0;i<a.length;i++){
            if(a[i]!=0){
                a[index]= a[i];
                index++;
            }
        }
        while(index<a.length){
            a[index] = 0;
            index++;
        }

        for(int num:a){
            System.out.print(num);
        }
    }
}
