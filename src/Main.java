import java.util.Scanner;
import models.User;
import utils.AuthService;
import utils.Quizservice;
import utils.QuestionService;

public class Main {
private static Scanner sc = new Scanner(System.in);

public static void main(String[] args) {
    while (true) {
        System.out.println("\n==== Online Quiz Application ====");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        switch (choice) {
            case 1:
                register();
                break;
            case 2:
                login();
                break;
            case 3:
                System.out.println("Exiting...");
                return;
            default:
                System.out.println("Invalid choice! Try again.");
        }
    }
}

private static void register() {
    System.out.print("Enter username: ");
    String username = sc.nextLine();
    System.out.print("Enter password: ");
    String password = sc.nextLine();
    System.out.print("Enter role (teacher/student): ");
    String role = sc.nextLine();
    System.out.print("Enter full name: ");
    String fullName = sc.nextLine();
    System.out.print("Enter email: ");
    String email = sc.nextLine();

    User user = new User(username, password, role, fullName, email);

    if (AuthService.register(user)) {
        System.out.println("Registration successful!");
    } else {
        System.out.println("Registration failed!");
    }
}

private static void login() {
    System.out.print("Enter username: ");
    String username = sc.nextLine();
    System.out.print("Enter password: ");
    String password = sc.nextLine();

    User user = AuthService.login(username, password);
    if (user == null) {
        System.out.println("Invalid credentials!");
        return;
    }

    System.out.println("Welcome " + user.getFullName() + "! You are logged in as " + user.getRole());

    if (user.getRole().equalsIgnoreCase("teacher")) {
        teacherMenu(user);
    } else {
        studentMenu(user);
    }
}

private static void teacherMenu(User user) {
    while (true) {
        System.out.println("\n==== Teacher Menu ====");
        System.out.println("1. Create Quiz");
        System.out.println("2. Logout");
        System.out.print("Choose an option: ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        switch (choice) {
            case 1:
                System.out.print("Enter quiz title: ");
                String title = sc.nextLine();
                int quizId = Quizservice.createQuiz(user, title);

                if (quizId != -1) {
                    System.out.println("Do you want to add questions to this quiz? (yes/no): ");
                    String ans = sc.nextLine();
                    while (ans.equalsIgnoreCase("yes")) {
                        QuestionService.addQuestion(quizId, sc);
                        System.out.print("Add another question? (yes/no): ");
                        ans = sc.nextLine();
                    }
                }
                break;
            case 2:
                System.out.println("Logging out...");
                return;
            default:
                System.out.println("Invalid choice!");
        }
    }
}

private static void studentMenu(User user) {
    while (true) {
        System.out.println("\n==== Student Menu ====");
        System.out.println("1. Attempt Quiz");
        System.out.println("2. Logout");
        System.out.print("Choose an option: ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        switch (choice) {
            case 1:
                QuestionService.displayQuizzes();
                System.out.print("Enter quiz ID to attempt: ");
                int quizId = sc.nextInt();
                sc.nextLine(); // consume newline
                QuestionService.attemptQuiz(quizId, sc, user.getId());
                break;
            case 2:
                System.out.println("Logging out...");
                return;
            default:
                System.out.println("Invalid choice!");
        }
    }
}

}
