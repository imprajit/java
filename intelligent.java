
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int low = 1;
        int high = 100;
        int attempts = 0;
        System.out.println("Think of a number between 1 and 100.");
        System.out.println("Answer H (higher), L (lower), or C (correct).");
        while (low <= high) {
            int guess = low + (high - low) / 2;
            attempts++;
            System.out.println("\nJava guesses: " + guess);
            System.out.print("Your feedback (H/L/C): ");
            String feedback = scan.next().trim();

            if (feedback.equalsIgnoreCase("C")) {
                System.out.println("Java found your number!");
                System.out.println("Attempts: " + attempts);
                break;
            } else if (feedback.equalsIgnoreCase("H")) {
                low = guess + 1;
            } else if (feedback.equalsIgnoreCase("L")) {
                high = guess - 1;
            } else {
                System.out.println("Invalid input! Enter H, L, or C.");
                attempts--;
            }
        }
        if (low > high) {
            System.out.println("Your feedback was inconsistent!");
        }
        scan.close();
    }
}
