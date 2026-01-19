import java.util.*;

public class Continue{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int count=1;
        do{
            int n= sc.nextInt();
            if(n%10==0){
                continue;
            }  
            System.out.println(n);
            count++;     
         }while(true);
    }
}