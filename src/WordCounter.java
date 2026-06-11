import java.util.Scanner;

public class WordCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Mətn daxil edin: ");
        String text = scanner.nextLine();

        String[] words = text.trim().split("\\s+");
        int charCount = text.replace(" ", "").length();

        System.out.println("Söz sayı: " + words.length);
        System.out.println("Simvol sayı (boşluqsuz): " + charCount);
    }
}
//branch changed