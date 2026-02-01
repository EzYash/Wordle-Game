import java.util.*;

class WordleGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        String[] words = {"APPLE", "GRAPE", "MANGO", "BERRY", "PEACH"};
        String secret = words[r.nextInt(words.length)];

        System.out.println("🎮 Welcome to Wordle!");
        System.out.println("Guess the 5-letter word. You have 6 tries.");

        for (int attempt = 1; attempt <= 6; attempt++) {
            System.out.print("\nAttempt " + attempt + ": ");
            String guess = sc.next().toUpperCase();

            if (guess.length() != 5) {
                System.out.println("❌ Enter exactly 5 letters!");
                attempt--;
                continue;
            }

            for (int i = 0; i < 5; i++) {
                if (guess.charAt(i) == secret.charAt(i)) {
                    System.out.print("🟩 ");
                } else if (secret.contains("" + guess.charAt(i))) {
                    System.out.print("🟨 ");
                } else {
                    System.out.print("⬜ ");
                }
            }

            if (guess.equals(secret)) {
                System.out.println("\n🎉 You guessed the word!");
                return;
            }
        }

        System.out.println("\n😢 Game Over! The word was: " + secret);
    }
}