 import java.util.*;

 public class Matrix{
    public static void rectangle(int row,int col){
            for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(i==0||i==row-1||j==0||j==col-1){
                    System.out.print("*");
                }
                else 
                {
                    System.out.print(" ");

                }
            }
            System.out.println();
        }
    }
    public static void inverted_pyramid(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
                    System.out.println();

        }

    }
    public static void pyramid_number(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void floyds_triangle(int n){
        int count=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(count+" ");
                count++;
            }
            System.out.println();
        }
    }
    public static void zero_one_triangle(int n){
        
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if((i+j)%2==0){
                System.out.print("1");
            }else{
                System.out.print("0");
            }
        }
                    System.out.println();

    }
}
 public static void butterfly(int n){
        
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
        }
                    System.out.println();

    }
            for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
        }
                    System.out.println();

    }
}
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        //int row=sc.nextInt();
       // int col=sc.nextInt();
       int n=sc.nextInt();
       butterfly(n);
 }
}