import java.util.Scanner;
class Main
{
    public static void main(String[]args)
    {
        int count = 0;
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a number:");
        int num = scan.nextInt();
        if(num>100 || num<0)
        {
            System.out.print("Enter number that is between 1 and 100");
            return;
        }
         System.out.println("Number divisble by "+num+" under 100:");
        for(int i=1;i<=100;i++) {
            if(i %num ==0)
            {
                System.out.println(i);
                count = count +1;
            }
        }
        System.out.print("Total numbers divide in "+num+" = "+count);
    }
}