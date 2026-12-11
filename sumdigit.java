import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scan.nextInt();
        int sum = 0;
        for (; num > 0; num = num / 10) {
            int digit = num % 10;
            sum = sum + digit;
        }
        System.out.println("Sum of digits = " + sum);
        scan.close();
    }
}