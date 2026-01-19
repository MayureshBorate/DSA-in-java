 import java.util.*;
 
 public class Subarray{
    public static void subarray(int arr[]){
        int maxsum=Integer.MIN_VALUE;
        int minsum=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            
            for(int j=i;j<arr.length;j++){
                for(int k=i;k<=j;k++){
                    System.out.print(arr[k]+" ");
                    sum+=arr[k];
                    if(sum>maxsum){
                        maxsum=sum;
                    }else if(sum<minsum){
                        minsum=sum;
                    }
                }
                System.out.println();
                System.out.println("Sum of subarray is "+sum);
                sum=0;

                
            }
            System.out.println();
            

        }
        System.out.println("Maximum sum of subarray is "+maxsum);
        System.out.println("Manimum sum of subarray is "+minsum);

    } 
    public static void main(String args[]){
        int arr[]={1,2,3,4,5};
        subarray(arr);
    }
}

 