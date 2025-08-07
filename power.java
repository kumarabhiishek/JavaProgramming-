public class power {
    public static int pow(int x,int n){
        if(n==0){
            return 1;
        }
        int power = pow(x,n-1);
        int ans = x * power;
        return ans;
    }
    public static void main(String arge []){
        System.out.println(pow(2, 10));
        
    }
    
}
