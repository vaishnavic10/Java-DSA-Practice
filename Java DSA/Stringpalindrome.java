import java.util.Scanner; 

public class Stringpalindrome {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); 
        System.out.print("Enter a string: ");
        String original = sc.nextLine();

        String cleaned = original.replaceAll("\\s+", "").toLowerCase();
        String reversed = "";

        for (int i = cleaned.length() - 1; i >= 0; i--) {
            reversed += cleaned.charAt(i);
        }

        if (cleaned.equals(reversed)) {
            System.out.println("Yes, it is a Palindrome.");
        } else {
            System.out.println("No, it is not a Palindrome.");
        }

        sc.close(); 
    }
}
