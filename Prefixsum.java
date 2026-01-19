 import java.util.*;
 
 public class Prefixsum{
    public static void subarray(int arr[]){
        int maxsum=Integer.MIN_VALUE;
        int sum=0;
        int prefix[]=new int[arr.length];
        prefix[0]=arr[0];
        for(int i=1;i<prefix.length;i++){
            prefix[i]=prefix[i-1]+arr[i];

        }
        for(int i=0;i<arr.length;i++){
            int start=i;
            
            for(int j=i;j<arr.length;j++){
                int end=j;
                    
                    sum=start==0 ? prefix[end]:prefix[end]-prefix[start-1];
                    if(sum>maxsum){
                        maxsum=sum;
                    }
                    }
                
                System.out.println();
                System.out.println("Sum of subarray is "+sum);

                
                }
            
            

        
        System.out.println("Maximum sum of subarray is "+maxsum);
    

    } 
    public static void main(String args[]){
        int arr[]={1,2,3,4,5};
        subarray(arr);
    }
}

 
