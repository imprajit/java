import java.util.ArrayList;
import java.util.Scanner;
  class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<String> queue = new ArrayList<>();
        int ticketNumber = 1;
        boolean running = true;
        while (running) {
            System.out.println("\n===== SMART QUEUE SIMULATOR =====");
            System.out.println("1. Add person");
            System.out.println("2. Serve next person");
            System.out.println("3. View queue");
            System.out.println("4. Search person");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            String choice = scan.nextLine();
            switch (choice) {
                case "1":
                    System.out.print("Enter person's name: ");
                    String name = scan.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty!");
                    } else {
                        String ticket = String.format("T%03d", ticketNumber);
                        queue.add(ticket + " - " + name);
                        ticketNumber++;

                        System.out.println("Added: " + ticket + " - " + name);
                    }
                    break;
                case "2":
                    if (queue.isEmpty()) {
                        System.out.println("The queue is empty!");
                    } else {
                        String servedPerson = queue.remove(0);
                        System.out.println("Now serving: " + servedPerson);
                    }
                    break;
                case "3":
                    if (queue.isEmpty()) {
                        System.out.println("The queue is empty!");
                    } else {
                        System.out.println("\nPeople waiting:");

                        for (int i = 0; i < queue.size(); i++) {
                            System.out.println((i + 1) + ". " + queue.get(i));
                        }
                    }
                    break;
                case "4":
                    System.out.print("Enter name to search: ");
                    String searchName = scan.nextLine().trim();
                    boolean found = false;
                    for (String person : queue) {
                        String personName = person.substring(
                            person.indexOf(" - ") + 3
                        );

                        if (personName.equalsIgnoreCase(searchName)) {
                            System.out.println("Found: " + person);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("Person not found in the queue.");
                    }
                    break;
                case "5":
                    running = false;
                    System.out.println("Queue simulator closed.");
                    break;
                default:
                    System.out.println("Invalid option! Choose 1 to 5.");
            }
        }
        scan.close();
    }
}
