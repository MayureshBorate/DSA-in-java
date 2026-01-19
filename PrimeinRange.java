 import java.util.*;
 public class PrimeinRange{
    public static boolean prime(int n){
        boolean isPrime=true;
        if(n==2){
            return isPrime=true;
        }else{
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return isPrime=false;
                
            }
        } 
         
    }
    return isPrime;
 }
 public static void primeinRange(int n){
    for(int i=2;i<=n;i++){
        if(prime(i)==true){
            System.out.println(i);
        }
    }
 }
 public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    primeinRange(n);
 }
 
}