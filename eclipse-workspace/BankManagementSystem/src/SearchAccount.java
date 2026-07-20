import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Scanner;

public class SearchAccount {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Search Account");
        System.out.print("Please enter the account: ");
        String accountNumber = sc.nextLine();

        searchAccountFile(accountNumber);

        sc.close();
    }

    // STEP 2: Check if the file exists in the data (account) folder
    // STEP 3: If it exists, read and display the details. Otherwise, show "no account was available"
    private static void searchAccountFile(String accountNumber) {
        File dataDir = new File("data");
        File file = new File(dataDir, accountNumber + ".txt");

        if (file.exists()) {
            System.out.println();
            System.out.println("Account Details:");
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            } catch (IOException e) {
                System.out.println("Error reading account: " + e.getMessage());
            }
        } else {
            System.out.println("No account was available for this account number.");
        }
    }
}