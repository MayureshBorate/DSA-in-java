 import java.util.*;
  public class Digitsum{
    public static void digitsum(int num){
        int rem;
        int sum=0;
        while(num>0){
            rem=num%10;
            sum+=rem;
            num=num/10;
        }
        System.out.println("The sum of digits is "+sum);
    }
    public  static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        digitsum(n);

    }
  }