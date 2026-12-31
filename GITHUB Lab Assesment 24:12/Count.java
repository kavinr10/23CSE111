import java.util.Scanner;
class Count{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number");
        int num=sc.nextInt();
        int c = 0;
        for (int i =1;i<=100;i++){
            if (i % 5 == 0){
                c = c+ i;
            }
        }
        System.out.println(c + " is the count of numbers divisible by 5 ");
    }
}