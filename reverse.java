public class reverse {
public static void main(String args[]){
    // int n = 10899;
    // while(n>0){
    //     int lastdigit=n%10;
    //     System.out.println(lastdigit);
    //     n = n/10;
    
    // }
    int n = 10899;
    int rev =0;
    while(n>0){
        int lastDigit = n%10;
        rev = (rev*10)+lastDigit;
        n=n/10;
    }
    System.out.println(rev);


}    
}
