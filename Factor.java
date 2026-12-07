import java.util.Scanner;
class Main
{
    public static void main(String[]args)
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("-----FIND FACTOR OF A NUMBER-----");
        System.out.print("Enter the number:");
        int num = scan.nextInt();
        System.out.println("Factors of " + num + ":");
        for(int i=1;i<=num;i++)
        {
            if(num %i == 0)
            {
                System.out.println(i);
            }
        }
    } 
}