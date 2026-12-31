import java.util.Scanner;
class Vote{
      public static void main(String[]args)
      { Scanner sc=new Scanner(System.in);
        System.out.print("Please enter the age:");
        int vote=sc.nextInt();
        if (vote>=18){
            System.out.print("Eligible to vote");
        }else{
             System.out.print("Not eligible to vote");
         }
}}
