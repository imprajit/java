import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("How many numbers? ");
        int num = scan.nextInt();
        int a = 0;
        int b = 1;
        int c;
        System.out.println("Fibonacci Series:");
        for (int i = 0; i < num; i++) {
            System.out.print(a + " ");

            c = a + b;
            a = b;
            b = c;
        }
        scan.close();
    }
}
