

import java.util.*;

public class Fact{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        for(int i=n-1;i>0;i--){
            n *=i;
        } 
        System.out.println("The Factorial of number is: "+ n);
                
}
}