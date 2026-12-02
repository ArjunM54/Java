class prnt_series2{
    int i,x,n;
    prnt_series2(int x, int n){
        this.x=x;
        this.n=n;
    }
    void display(){
        float sum =0;
        float power=1;
        for(i=1;i<=n;i++){
            power = power*x;
            sum=sum+(1/power);
        }
        System.out.println(sum);
    }
}
public class series2 {
    public static void main(String[] args) {
        prnt_series2 op = new prnt_series2(2,10);
        op.display();
    }
}
