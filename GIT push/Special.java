import java.util.Scanner;
class Special{
      public static void main(String[]args)
      { Scanner sc=new Scanner(System.in);
        System.out.print("Please enter the number:");
        int num=sc.nextInt();
        int sum=0;
        while(num>0){ 
             int digit=num%10;
             sum=sum+digit;
             num=num/10;
        }
        if (sum%2==0){
            System.out.print("Special number");
        }else{
              System.out.print("Not Special number");
        }
        
}}
