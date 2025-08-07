public class Reccursion1 {
    public static void printDec(int n){
        if(n==1){
            System.out.println(1);
            return;
        }
         printDec(n-1);
        System.out.println(n +" ");
       
    }
    public static void main(String args[]){
       int n = 10;
       printDec(n);
    }
    
}
