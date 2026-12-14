import java.util.Scanner;
class Main
{
    public static void main(String[]args)
    {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a word:");
        String original = scan.nextLine();
        String reverse = "";
       for (int i = original.length() - 1; i >= 0; i--)
        {
           reverse = reverse + original.charAt(i);
        }
         if(original.equalsIgnoreCase(reverse))
           {
            System.out.print("Yes this is a Palindrome word");
           }
           else {
            System.out.print("No this is not a Palindrome word");
           }
    }
}