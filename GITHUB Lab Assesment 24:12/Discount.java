import java.util.Scanner;
class Discount{
      public static void main(String[]args)
      { Scanner sc=new Scanner(System.in);
        int Amount=sc.nextInt();
        if (Amount>1000){
            System.out.print("Discount applicable");
        }else{
             System.out.print("Discount not applicable");
         }
}}
