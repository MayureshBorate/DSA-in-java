 import java.util.*;
 public class BinToDec{
    public static void binToDec(int binNum){
        int myNum=binNum;
        int decNum=0;
        int pow=0;
        while(binNum>0){
            int lastDigit=binNum % 10;
            decNum+=(lastDigit*(int)Math.pow(2,pow));
            pow++;
            binNum=binNum/10;

        }
        System.out.println("Binary number of "+myNum +" is "+decNum);

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        binToDec(n);
    }
 }