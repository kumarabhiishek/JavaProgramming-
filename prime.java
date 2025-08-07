import java.util.*;
public class prime {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int n = sc.nextInt();
        if(n==2){
            System.out.println("The number is prime");
        }else{
            boolean isPrime=true;
        for(int i =2;i<n-1;i++){
            if(n%2==0){
                isPrime=false;
            }
        }
        if(isPrime==true){
            System.out.println("The number is Prime");
        }else{
            System.out.println("The number is not Prime");
        }
        }
        boolean isPrime=true;
        for(int i =2;i<n-1;i++){
            if(n%2==0){
                isPrime=false;
            }
        }
        if(isPrime==true){
            System.out.println("The number is Prime");
        }else{
            System.out.println("The number is not Prime");
        }
    }
    
}
