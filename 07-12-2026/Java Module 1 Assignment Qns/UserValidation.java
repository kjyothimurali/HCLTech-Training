import java.util.Scanner;

class InvalidUsernameException extends Exception {
    InvalidUsernameException(String msg) {
        super(msg);
    }
}

class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) {
        super(msg);
    }
}

class UnderageUserException extends Exception {
    UnderageUserException(String msg) {
        super(msg);
    }
}

class MalformedEmailException extends Exception {
    MalformedEmailException(String msg) {
        super(msg);
    }
}

public class UserValidation {

    static void validate(String str) throws Exception {
        String[] data = str.split(",", -1);

        if (data.length != 3) {
            throw new IllegalArgumentException("Invalid input format");
        }

        String username = data[0].trim();
        String email = data[2].trim();

        if (!username.matches("[a-zA-Z0-9_]{3,}")) {
            throw new InvalidUsernameException("Invalid username");
        }

        int age;

        try {
            age = Integer.parseInt(data[1].trim());
        } catch (NumberFormatException e) {
            throw new InvalidAgeException("Age must be a number");
        }

        if (age <= 0 || age > 120) {
            throw new InvalidAgeException("Invalid age");
        }

        if (age < 18) {
            throw new UnderageUserException("User must be at least 18 years old");
        }

        if (!email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
            throw new MalformedEmailException("Invalid email address");
        }

        System.out.println("User details are valid");
        System.out.println("Username: " + username);
        System.out.println("Age: " + age);
        System.out.println("Email: " + email);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter username, age and email separated by commas:");
        String str = sc.nextLine();

        try {
            validate(str);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}