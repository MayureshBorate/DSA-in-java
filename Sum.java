

import java.util.*;

public class Sum{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int choice;
        int oddsum=0;
        int evensum=0;
        System.out.println("Enter the numbers:");
        do{  
            int n=sc.nextInt();
            if(n%2==0){
                evensum +=n;
            }else{
                oddsum +=n;
            }
            System.out.println("If you want to continue press 1 and 0 if don't:");
             choice=sc.nextInt();
        } 
        while(choice==1);
        System.out.println("The sum of odd numbers is "+ oddsum);
                System.out.println("The sum of even numbers is "+ evensum);    
    }
}