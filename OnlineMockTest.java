import java.util.*;

class User {
    String username;
    String password;
    int score;
    Map<Integer, String> answers = new HashMap<>();

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.score = 0;
    }
}

class Question {
    int qNo;
    String questionText;
    String[] options;
    String correctAnswer;

    public Question(int qNo, String questionText, String[] options, String correctAnswer) {
        this.qNo = qNo;
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

public class OnlineMockTest {
    static Scanner sc = new Scanner(System.in);
    static Map<String, User> users = new HashMap<>();
    static List<Question> questions = new ArrayList<>();

    public static void main(String[] args) {
        // Hardcoded users (later will come from DB)
        users.put("user1", new User("user1", "pass1"));
        users.put("admin", new User("admin", "admin123"));

        // Sample questions
        questions.add(new Question(1, "Java is a ___ language?",
                new String[]{"A. Object-Oriented", "B. Procedural", "C. Functional", "D. Machine"}, "A"));
        questions.add(new Question(2, "Which keyword is used to inherit a class in Java?",
                new String[]{"A. super", "B. this", "C. extends", "D. implements"}, "C"));
        questions.add(new Question(3, "Which method is the entry point in Java?",
                new String[]{"A. start()", "B. run()", "C. main()", "D. init()"}, "C"));

        System.out.println("===== Online Mock Test Platform =====");
        System.out.print("Login as User/Admin: ");
        String loginType = sc.nextLine();

        if (loginType.equalsIgnoreCase("admin")) {
            adminLogin();
        } else {
            userLogin();
        }
    }

    // User Login
    static void userLogin() {
        System.out.print("Enter Username: ");
        String username = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (users.containsKey(username) && users.get(username).password.equals(password) && !username.equals("admin")) {
            System.out.println("Login Successful!");
            startUserTest(users.get(username));
        } else {
            System.out.println("Invalid user credentials!");
        }
    }

    // Admin Login
    static void adminLogin() {
        System.out.print("Enter Admin Username: ");
        String username = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (users.containsKey(username) && users.get(username).password.equals(password) && username.equals("admin")) {
            System.out.println("Admin Login Successful!");
            viewUserProfiles();
        } else {
            System.out.println("Invalid admin credentials!");
        }
    }

    // Start Test
    static void startUserTest(User user) {
        System.out.print("Enter Test Unique Key: ");
        String testKey = sc.nextLine();
        System.out.println("Test Key Accepted!");

        System.out.println("\nNumber of Questions: " + questions.size());
        System.out.println("Time Duration: 5 minutes");

        System.out.print("\nPress 'START' to begin: ");
        String start = sc.nextLine();
        if (!start.equalsIgnoreCase("START")) {
            System.out.println("Test cancelled.");
            return;
        }

        // Take test
        for (Question q : questions) {
            System.out.println("\nQ" + q.qNo + ". " + q.questionText);
            for (String option : q.options) {
                System.out.println(option);
            }
            System.out.print("Your Answer (A/B/C/D): ");
            String ans = sc.nextLine().toUpperCase();
            user.answers.put(q.qNo, ans);
        }

        // Review answers
        System.out.println("\nReview Your Answers:");
        for (Question q : questions) {
            System.out.println("Q" + q.qNo + ": Your Answer: " + user.answers.get(q.qNo));
        }

        System.out.print("\nType 'SUBMIT' to submit your test: ");
        String submit = sc.nextLine();
        if (submit.equalsIgnoreCase("SUBMIT")) {
            evaluate(user);
        } else {
            System.out.println("Test not submitted.");
        }
    }

    // Evaluate test
    static void evaluate(User user) {
        int score = 0;
        for (Question q : questions) {
            if (user.answers.get(q.qNo).equals(q.correctAnswer)) {
                score++;
            }
        }
        user.score = score;
        System.out.println("Test Submitted Successfully!");
        System.out.println("Your Score: " + score + "/" + questions.size());
    }

    // Admin View User Profiles
    static void viewUserProfiles() {
        System.out.println("\n===== User Profiles =====");
        for (User u : users.values()) {
            if (!u.username.equals("admin")) {
                System.out.println("Username: " + u.username + " | Score: " + u.score);
            }
        }
    }
}
