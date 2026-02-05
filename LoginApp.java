import java.io.Console;

public class LoginApp {

    public static void main(String[] args) {

//login credentials
        String correctUsername = "tin3y";
        String correctPassword = "1952";

//maximum number of login attempts
        int attempts = 3;
        Console console = System.console();

        // Check if console is available
        if (console == null) {
            System.out.println("Please run this program in Command Prompt or PowerShell.");
            return;
        }

        while (attempts > 0) {

            String username = console.readLine("Enter Username: ");
            // Password input is hidden using Console.readPassword()

            char[] passwordArray = console.readPassword("Enter Password: ");
            String password = new String(passwordArray);

            if (username.equals(correctUsername) && password.equals(correctPassword)) {
                System.out.println("Login successful. Welcome!");
                return;
            } else {
                attempts--;
                System.out.println("Incorrect username or password.");
                System.out.println("Remaining attempts: " + attempts);
            }
        }

        // Account locked after 3 failed attempts
        System.out.println("Account locked. Too many failed attempts.");
    }
}
