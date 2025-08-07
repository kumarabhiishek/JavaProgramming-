public class Reccursion3 {
    public static int SumOfN(int n){
        if(n==1){
            return 1;
        }
         int sum = SumOfN(n-1);
        int finalSUm = n+sum;
        return finalSUm;
    }
    public static void main(String args[]){
        int n = 5;
        System.out.println(SumOfN(n));
    }
    
}
