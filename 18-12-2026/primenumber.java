public class primenumber {
    public static void main(String[] args) {
        int num = 4;
        boolean is_prime = true;
        for(int i =2;i<num;i++){
            if(num%i==0){
                is_prime = false;
                break;
            }
        }
        if(is_prime){
            System.out.println("Prime Number");
        }
        else{
            System.out.println("Not a Prime Number");
        }
    }
}
