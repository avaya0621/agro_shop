import java.util.Scanner;

public class Controller {
    private Scanner scanner;

    public Controller() {
        scanner = new Scanner(System.in);
    }

    public void processInput() {
        String input;
        while (true) {
            System.out.print("Enter command (type 'exit' to quit): ");
            input = scanner.nextLine();
            if ("exit".equalsIgnoreCase(input)) {
                System.out.println("Exiting application.");
                break;
            }
            System.out.println("You entered: " + input);
            // Here you can add more processing logic
        }
    }
}
