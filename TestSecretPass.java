
import java.util.Scanner;

public class TestSecretPass {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        SecretPass sp = new SecretPass();

        System.out.println("================================");
        System.out.println("       SECRETPASS PROGRAM");
        System.out.println("================================");

        while (true) {

            System.out.print("\nEnter your text: ");
            String input = scanner.nextLine();

            // Check if user wants to cancel
            if (input.equalsIgnoreCase("cancel")) {
                System.out.println("\nInput cancelled.");
                System.out.println("Program terminated.");
                scanner.close();
                return;
            }

            // Check input validity
            if (sp.checkStringValidity(input)) {

                sp.setInString(input);

                int length = sp.getStringLen(input);

                String result = sp.shiftChar(input, length);

                sp.setOutString(result);

                System.out.println("\n================================");
                System.out.println("          RESULTS");
                System.out.println("================================");

                System.out.println("Original Input : " + sp.getInString());
                System.out.println("String Length  : " + length);
                System.out.println("SecretPass     : " + sp.getOutString());

                System.out.println("================================");

                scanner.close();
                return;

            } else {

                System.out.println("Invalid input!");
                System.out.println("Please enter lowercase letters (a-z),");
                System.out.println("numbers (0-9), or spaces only.");
                System.out.println("Type 'cancel' to exit.");
            }
        }
    }
}
