import java.util.Scanner;
class Number{
      public static void main(String[]args)
      { Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();
        if (number>0){
            System.out.print("Positive");
        }else if (number<0){
             System.out.print("Negative");
         }else{
              System.out.print("0");
              }
}}
