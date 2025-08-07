public class rangePrime {
    public static void primeInRange(int n){
        boolean isPrime;
        for(int i =2;i<=n;i++){
            if(isPrime(i)){
                System.out.println(i+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        System.out.println(primeInRange(20));
    }
     
}
