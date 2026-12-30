import java.util.ArrayList;
import java.util.Scanner;

public class PasswordPolicyEngine {

    public static boolean perfectLength(String password) {
        if (password.length() >= 8 && password.length() < 21) {
            return true;
        }

        return false;
    }

    public static boolean haveSpace(String password) {

        for (int i = 0; i < password.length(); i++) {
            if (password.charAt(i) == 32) {
                return true;
            }
        }

        return false;
    }

    public static boolean anyUppercaseCharacter(String password) {

        for (int i = 0; i < password.length(); i++) {
            if (password.charAt(i) >= 65 && password.charAt(i) <= 90)
                return true;
        }

        return false;

    }

    public static boolean anyLowercaseCharacter(String password) {

        for (int i = 0; i < password.length(); i++) {
            if (password.charAt(i) >= 97 && password.charAt(i) <= 122)
                return true;
        }

        return false;
    }

    public static boolean anyDigits(String password) {
        for (int i = 0; i < password.length(); i++) {

            if (password.charAt(i) >= 48 && password.charAt(i) <= 57)
                return true;

        }

        return false;
    }

    public static boolean checkingRepeatingStreaks(String password) {

        int totalRepeatingCharacter = 1;
        for (int i = 1; i < password.length(); i++) {
            if (password.charAt(i - 1) == password.charAt(i)) {
                totalRepeatingCharacter++;
            }

            else {
                totalRepeatingCharacter = 1;
            }

            if (totalRepeatingCharacter == 3) {
                return true;
            }

        }

        return false;
    }

    public static boolean checkingBannedWords(String password) {
        String[] blackList = { "password", "admin", "qwerty", "1234" };

        String password1 = password.toLowerCase();

        for (int i = 0; i < blackList.length; i++) {

            if (password1.contains(blackList[i])) {
                return true;
            }
        }

        return false;
    }

    public static boolean specialCharacterChecker(String password) {

        for (int i = 0; i < password.length(); i++) {
            if (password.charAt(i) >= 33 && password.charAt(i) <= 47) {
                return true;
            }

            if (password.charAt(i) >= 58 && password.charAt(i) <= 64) {
                return true;
            }

            if (password.charAt(i) >= 91 && password.charAt(i) <= 96) {
                return true;
            }

            if (password.charAt(i) >= 123 && password.charAt(i) <= 126) {
                return true;
            }

        }

        return false;
    }

    public static int scoreValidation(String password) {

        int passwordScore = 0;

        if (perfectLength(password))
            passwordScore++;

        if (!haveSpace(password))
            passwordScore++;

        if (anyUppercaseCharacter(password))
            passwordScore++;

        if (anyLowercaseCharacter(password))
            passwordScore++;

        if (anyDigits(password))
            passwordScore++;

        if (!checkingRepeatingStreaks(password))
            passwordScore++;

        if (!checkingBannedWords(password))
            passwordScore++;

        if (specialCharacterChecker(password))
            passwordScore++;

        return passwordScore;

    }

    public static String strengthRating(String password) {

        int num = scoreValidation(password);

        if (num == 8) {
            return "STRONG (Accepted)";
        }

        if (num == 6 || num == 7) {
            return "MODERATE (Needs Improvement)";
        }

        return "WEAK (Rejected)";
    }

    public static StringBuilder maskingThePassword(String password) {

        StringBuilder Password = new StringBuilder(password);

        if (Password.length() > 2) {
            for (int i = 1; i < Password.length() - 1; i++) {
                Password.setCharAt(i, '*');
            }
        }

        else {
            for (int i = 0; i < Password.length(); i++) {
                Password.setCharAt(i, '*');
            }
        }

        return Password;

    }

    public static ArrayList<String> auditPassword(String password) {

        ArrayList<String> violationList = new ArrayList<>();

        if (!perfectLength(password)) {
            violationList.add("- Must be in between 8 & 20 characters");
        }

        if (haveSpace(password))
            violationList.add("- Must not contain space");

        if (!anyUppercaseCharacter(password))
            violationList.add("- Must contain at least one Uppercase character");

        if (!anyLowercaseCharacter(password))
            violationList.add("- Must contain at least one Lowercase character");

        if (!anyDigits(password))
            violationList.add("- Must contain at least one Digits character");

        if (checkingRepeatingStreaks(password))
            violationList.add("- Must not contain 3 or more identical character in a row");

        if (checkingBannedWords(password))
            violationList.add("- Must not contain banned patterns (password, admin, qwerty, 1234)");

        if (!specialCharacterChecker(password))
            violationList.add("- Must contain at least one Special character");

        return violationList;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password to audit (or type 'exit' to quit): ");
        String password = sc.nextLine();

        while (!password.equalsIgnoreCase("exit")) {

            System.out.println("--- Audit Report ---");

            System.out.println("Masked Password : " + maskingThePassword(password));
            System.out.println("Score           : " + scoreValidation(password) + " / 8 ");
            System.out.println("Verdict         : " + strengthRating(password));

            ArrayList<String> violationList = auditPassword(password);

            System.out.println("Violation List  : ");

            if (!violationList.isEmpty()) {
                for (String rules : violationList) {
                    System.out.println(rules);
                }
            }

            else {
                System.out.println("None");
            }

            System.out.println("--------------------");
            System.out.print("Enter password to audit (or type 'exit' to quit): ");
            password = sc.nextLine();

        }

        System.out.println("Auditor closed.");

        sc.close();

    }
}
