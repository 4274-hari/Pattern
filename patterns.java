package pattern;

import java.util.Scanner;

public class patterns {

    void pattern10(int n){
         int count = (n+1)/2;
        for(int row=1;row<=n;row++){
           
            if(row<=(n+1)/2){
                for(int i=1;i<=row;i++){
                    System.out.print("*");

                }
                System.out.println();
            }
            else{
                for(int i=count-1;i>=1;i--){
                    System.out.print("*");
                }
                count=count-1;
                System.out.println();
            }
        }
    }
    void pattern11(int n){

        for ( int row = 1 ;row <= n ; row++)
        {
            for ( int col =1 ; col <= row ; col++){
                if(row%2!=0){
                    int value = col % 2==0 ? 0 : 1;
                    System.out.print(value );
                }
                else{
                     int value = col % 2==0 ? 1 : 0;
                    System.out.print(value );
                }
            }
            System.out.println();
        }
    }
    void pattern12(int n){
        for (int row = 1  ; row <=n ; row++){
            for (int col = 1 ; col <= row ; col++){
                System.out.print(col);
            }
            for( int space = 0 ; space <2*(n-row) ; space ++){
                System.out.print(" ");
            }
            for ( int col = row ; col >=1; col --){
                System.out.print(col);
            }
            System.out.println();
        }
    }
    void pattern13(int n){
        int value=1;
        for (int row = 1 ; row <=n ; row++)
        {
            for (int col = 1 ; col <= row ; col++)
            {
                System.out.print(value);
                value++;
            }
            System.out.println();
        }

    }
    void pattern14(int n ){
         String[] Value = {"A","B","C","D","E"};
          for (int row = 0 ; row <n ; row++)
        {
            for (int col = 0 ; col <= row ; col++)
            {
                System.out.print(Value[col]);
            }
            System.out.println();
        }

    

    }
    void pattern15(int n){
        int newn= n; 
         String[] Value = {"A","B","C","D","E"};
          for (int row = 0 ; row <n ; row++)
        {
            for (int col = 0 ; col <= newn-1 ; col++)
            {
                System.out.print(Value[col]);
            }
            System.out.println();
            newn--;
        }
    }
    void pattern16(int n){
        String[] Value = {"A","B","C","D","E"};
        for(int row=0 ; row<n ; row++){
            for (int col=0 ; col <=row ; col ++){
                System.out.print(Value[row]);
            }
            System.out.println();
        }

    }
   
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        patterns obj = new patterns();
        obj. pattern16(n);
        
    }
    
}
