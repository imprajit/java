import java.util.Scanner;
class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        boolean valid = true;
        double average = 0;
        System.out.println("--- STUDENT GRADE ---");
        System.out.print("Enter the Malayalam mark: ");
        int mark = scan.nextInt();
        if (mark < 0 || mark > 100) {
            System.out.println("Invalid mark");
            valid = false;
        }
        System.out.print("Enter the English mark: ");
        int mark1 = scan.nextInt();
        if (mark1 < 0 || mark1 > 100) {
            System.out.println("Invalid mark");
            valid = false;
        }

        System.out.print("Enter the Mathematics mark: ");
        int mark2 = scan.nextInt();
        if (mark2 < 0 || mark2 > 100) {
            System.out.println("Invalid mark");
            valid = false;
        }
        System.out.print("Enter the Physics mark: ");
        int mark3 = scan.nextInt();
        if (mark3 < 0 || mark3 > 100) {
            System.out.println("Invalid mark");
            valid = false;
        }
        System.out.print("Enter the Chemistry mark: ");
        int mark4 = scan.nextInt();

        if (mark4 < 0 || mark4 > 100) {
            System.out.println("Invalid mark");
            valid = false;
        }
        if (valid) {

            int total = mark + mark1 + mark2 + mark3 + mark4;
            average = total / 5.0;
            System.out.println("\nTotal: " + total);
            System.out.println("Average: " + average);
            if (average >= 90) {
                System.out.println("Grade: A");
                System.out.println("Outstanding! Keep up the excellent work!");
            }
            else if (average >= 80) {
                System.out.println("Grade: B");
                System.out.println("Great job! You're very close to excellence!");
            }
            else if (average >= 70) {
                System.out.println("Grade: C");
                System.out.println("Good effort! Keep improving!");
            }
            else if (average >= 60) {
                System.out.println("Grade: D");
                System.out.println("You're making progress. Work a little harder!");
            }
            else if (average >= 50) {
                System.out.println("Grade: E");
                System.out.println("Don't give up! Focus more on your studies!");
            }
            else {
                System.out.println("Grade: Fail");
                System.out.println("Don't lose hope. Learn from mistakes and try again!");
            }
        }
        else {
            System.out.println("\nCannot calculate grade because marks are invalid.");
        }
        scan.close();
    }
}