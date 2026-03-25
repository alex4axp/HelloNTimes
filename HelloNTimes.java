package hellontimes;

import java.util.Scanner;

public class HelloNTimes {
    public static void main(String[] args) {
    Scanner inp=new Scanner(System.in);
        System.out.print("Enter the number of times you want to print \"Hello\": ");
         int n=inp.nextInt();
         for (int i =0;i<n;i++){
             System.out.println("Hello : "+(i+1));
        
         }
    
    
        
        
        
   }
    
}
