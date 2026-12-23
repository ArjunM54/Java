public class array8 {
    public static void main(String[] args) {
        
        int arr[] ={10,20,30,5,1};

        int target = 6;
        boolean found = false;
        for(int i=0;i<arr.length;i++){
            if(arr[i] == target){
                found = true;
                System.out.println("Element found at the index: "+i);
                break;
            }
        }
        if(found){
            System.out.println("Found: "+target);
        }else{
            System.out.println("Element not found");
        }
    }
}
