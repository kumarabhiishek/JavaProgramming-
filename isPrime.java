public class isPrime{
    public static boolean isPrime1(int n){
        if(n==2){
            return true;
        }
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%2==0){
                return false;
            }
        }
        return true;
    }
    
    public static void main(String args[]){
        System.out.println(isPrime1(5));

    }
}