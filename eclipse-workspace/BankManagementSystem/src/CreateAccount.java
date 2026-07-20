import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CreateAccount {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Create New Account");
        System.out.println("Please enter the following details to open an account:");

        System.out.print("Please enter the account holder name: ");
        String name = sc.nextLine();

        System.out.print("Please enter your birthday (dd-mm-yyyy): ");
        String dob = sc.nextLine();

        System.out.println();
        System.out.println("You entered:");
        System.out.println("NAME: " + name);
        System.out.println("DOB: " + dob);
        System.out.println();

        System.out.print("Do you want to create an account? Please confirm (Y or N): ");
        String confirm = sc.nextLine();

        // STEP 1: Once user enters all details and clicks Y to save
        if (confirm.equalsIgnoreCase("Y")) {

            // STEP 2: Generate a unique number that is the account number
            String accountNumber = generateAccountNumber();

            // STEP 3 & 4: Create a new file named <account_number>.txt
            //             and store the entered details into it
            saveAccountToFile(accountNumber, name, dob);

            System.out.println();
            System.out.println("Account created successfully!");
            System.out.println("Your account number is: " + accountNumber);
        } else {
            System.out.println("Account creation cancelled.");
        }

        sc.close();
    }

    // STEP 2: Generate a unique 7-digit account number
    private static String generateAccountNumber() {
        int number = 1000000 + (int) (Math.random() * 9000000);
        return String.valueOf(number);
    }

    // STEP 3: Create a new file, file name = account number (e.g. 1234567.txt)
    // STEP 4: Store details in the file as:
    //         NAME: NAME
    //         DOB: DD-MM-YYYY
    private static void saveAccountToFile(String accountNumber, String name, String dob) {
        File dataDir = new File("data");
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }

        File file = new File(dataDir, accountNumber + ".txt");   // <-- file name = account number

        try (FileWriter writer = new FileWriter(file)) {
            writer.write("NAME: " + name + "\n");
            writer.write("DOB: " + dob + "\n");
        } catch (IOException e) {
            System.out.println("Error saving account: " + e.getMessage());
        }
    }
}