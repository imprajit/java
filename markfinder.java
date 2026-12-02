import java.util.HashMap;
import java.util.Scanner;
class main{
    public static void main(String[]args)
    {
        Scanner scan = new Scanner(System.in);
        HashMap<String, Integer> students = new HashMap<>();
        students.put("Rahul",95);
        students.put("Harshit",76);
        students.put("Mohan",98);
        students.put("Meghana",87);
        System.out.println("-----STUDENTS MARKS-----");
       System.out.print("Enter the students name:");
       String name = scan.nextLine();
        if (students.containsKey(name)) {
            System.out.println("Your marks: " + students.get(name));
        } else {
            System.out.println("Student not found!");
        }
    }
}