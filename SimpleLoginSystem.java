import java.util.HashMap;
import java.util.Scanner;

public class SimpleLoginSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Dummy credentials stored in HashMap
        HashMap<String, String> users = new HashMap<>();
        users.put("admin", "admin123");
        users.put("user", "user123");
        users.put("john", "john123");

        System.out.println("===== Login System =====");

        System.out.print("Enter Username: ");
        String username = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        // Validation logic
        if (users.containsKey(username) && users.get(username).equals(password)) {
            System.out.println("Login Successful! Welcome, " + username + " 🎉");
        } else {
            System.out.println("Login Failed! Invalid username or password ❌");
        }

        scanner.close();
    }
}
