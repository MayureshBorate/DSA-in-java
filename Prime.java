import java.util.*;
 public class Prime{
    public static void prime(int n){
        boolean isPrime=true;
        if(n==2){
            System.out.println("Number is prime");
        }else{
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                isPrime=false;
                break; 
            }
        } 
        if(isPrime==true){
            System.out.println("Number is prime");
        }else{
            System.out.println("Number is not prime");
        }
    }
 }
 public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    prime(n);
 }
 
}