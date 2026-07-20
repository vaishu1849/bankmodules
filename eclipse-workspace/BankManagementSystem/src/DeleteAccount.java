import java.io.File;
import java.util.Scanner;

public class DeleteAccount {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Delete Account");
        System.out.print("Please enter the account to delete: ");
        String accountNumber = sc.nextLine();

        System.out.print("Do you want to delete this account? Please confirm (Y or N): ");
        String confirm = sc.nextLine();

        if (confirm.equalsIgnoreCase("Y")) {
            deleteAccountFile(accountNumber);
        } else {
            System.out.println("Account deletion cancelled.");
        }

        sc.close();
    }

    // STEP 2: Check if the file exists in the data (account) folder
    // STEP 3: If it exists, delete it. Otherwise, show "no account was available to delete"
    private static void deleteAccountFile(String accountNumber) {
        File dataDir = new File("data");
        File file = new File(dataDir, accountNumber + ".txt");

        if (file.exists()) {
            boolean deleted = file.delete();
            if (deleted) {
                System.out.println("Account " + accountNumber + " deleted successfully.");
            } else {
                System.out.println("Something went wrong. Could not delete the account.");
            }
        } else {
            System.out.println("No account was available to delete.");
        }
    }
}