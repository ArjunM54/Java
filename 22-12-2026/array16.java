public class array16 {
    public static void main(String[] args) {
        
        int[] a = {1,2,3,4,3,5,2};
        int i;int j;
        int l = a.length;
        boolean[] visited = new boolean[l];
        for(i=0;i<l;i++){
            if(visited[i]){
                continue;
            }
            int count = 1;
            for(j=i+1;j<l;j++){
                if(a[i]==a[j]){
                    count++;
                    visited[j]=true;
                }
            }
            System.out.println(a[i]+" : "+count);
        }
    }
}
