 import java.util.*;
  public class Palindrome{
    public static void palindrome(int num){
        int mynum=num;
        int rev=0;
        int rem;
        while(num>0){
            rem=num%10;
            rev=(rev*10)+rem;
            num=num/10;
        }
        if(mynum==rev){
            System.out.println("It is a palindrome");
        }else{
            System.out.println("It is not a palindrome");

        }
    }
    public static void main(String args []){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        palindrome(n);
    }
  }