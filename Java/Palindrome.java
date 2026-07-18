import java.util.Scanner;

class Palindrome {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a text: ");
        String text = sc.nextLine();

        String reverse = "";

        
        for (int i = text.length() - 1; i >= 0; i--) {
            reverse = reverse + text.charAt(i);
        }

       
        if (text.equalsIgnoreCase(reverse)) {
            System.out.println("The given text is a Palindrome.");
        } else {
            System.out.println("The given text is Not a Palindrome.");
        }

        sc.close();
    }
}