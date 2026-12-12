import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int ecount = 0;
        int ocount = 0;
        System.out.print("Enter a number: ");
        int num = scan.nextInt();
        for (; num > 0; num = num / 10) {
            int digit = num % 10;
            if (digit % 2 == 0) {
                ecount++;
            } else {
                ocount++;
            }
        }
        System.out.println("Even digits: " + ecount);
        System.out.println("Odd digits: " + ocount);
    }
}
