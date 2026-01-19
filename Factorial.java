 import java.util.*;
  public class Factorial{
    public  static int fact(int n){
        int f=1;
        if(n<0){
            System.out.println("Enter the valid number");
        }else{
        for(int i=1;i<=n;i++){
            f *=i;
        }
    }
    return f;
    }
    public static void binCoeff(int n,int r){
        int fact_n= fact(n);
        int fact_r= fact(r);
        int fact_nmr= fact(n-r);
        int binCoeff=fact_n/(fact_r*fact_nmr);
        System.out.println("Binomial coefficient is "+binCoeff);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int r=sc.nextInt();
        binCoeff(n, r);
    }
  }