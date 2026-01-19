 import java.util.*;
 public class Avg{
    public static void avg(float a,float b,float c){
        float sum=(a+b+c);
        float avg=sum/3;
        System.out.println("Avg is: "+ avg);


    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        float a=sc.nextFloat();
        float b=sc.nextFloat();
        float c=sc.nextFloat();
        avg(a,b,c);
    }
 }