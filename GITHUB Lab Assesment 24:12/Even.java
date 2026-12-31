import java.util.Scanner;
class Even{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number");
        int num=sc.nextInt();
        int sum=0;
        int c = 0;
        for (int i =1;i<=num;i++){
            if (i % 2 == 0){
                sum = sum + i;
            System.out.println(sum + " is the sum of even numbers ");
            }
        }
    }
}