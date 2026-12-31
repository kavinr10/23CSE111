import java.util.Scanner;
class Palindrom{
      public static void main(String[]args)
      { Scanner sc=new Scanner(System.in);
        System.out.print("Please enter the number:");
        int num=sc.nextInt();
        int original=num;
        int rev=0;
        while(num>0){ 
             int digit=num%10;
             rev=rev*10+digit;
             num=num/10;
        }
        if (rev==original){
        	System.out.print("Palindrom number");
        }else{
             System.out.print("Not a Palindrom number");
         }
}}
