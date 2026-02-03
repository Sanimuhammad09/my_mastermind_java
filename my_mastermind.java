import java.util.*;

public class my_mastermind {

    private static final int CODE_LENGTH = 4;
    private static final List<Character> VALID_PIECES = Arrays.asList('0', '1', '2', '3', '4', '5', '6', '7', '8');

    public static void main(String[] args) {
        String secretCode = null;
        int attempts = 10;

        // Argument parsing
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("-c") && i + 1 < args.length) {
                secretCode = args[i + 1];
                i++;
            } else if (args[i].equals("-t") && i + 1 < args.length) {
                try {
                    attempts = Integer.parseInt(args[i + 1]);
                } catch (NumberFormatException e) {
                    // Ignore invalid number format, stick to default
                }
                i++;
            }
        }

        if (secretCode == null) {
            secretCode = generateRandomCode();
        }

        System.out.println("Will you find the secret code?");
        System.out.println("---");

        try (Scanner scanner = new Scanner(System.in)) {
            for (int round = 0; round < attempts; round++) {
                System.out.println("Round " + round);
                String input = "";

                while (true) {
                    System.out.print(">");
                    if (!scanner.hasNextLine()) {
                        return; // End of input
                    }
                    input = scanner.nextLine();

                    if (isValidInput(input)) {
                        break;
                    } else {
                        System.out.println("Wrong input!");
                    }
                }

                if (input.equals(secretCode)) {
                    System.out.println("Congrats! You did it!");
                    return;
                } else {
                    int wellPlaced = countWellPlaced(secretCode, input);
                    int misplaced = countMisplaced(secretCode, input);
                    System.out.println("Well placed pieces: " + wellPlaced);
                    System.out.println("Misplaced pieces: " + misplaced);
                    System.out.println("---");
                }
            }
        }
    }

    private static String generateRandomCode() {
        List<Character> pieces = new ArrayList<>(VALID_PIECES);
        Collections.shuffle(pieces);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < CODE_LENGTH; i++) {
            sb.append(pieces.get(i));
        }
        return sb.toString();
    }

    private static boolean isValidInput(String input) {
        if (input.length() != CODE_LENGTH) {
            return false;
        }

        // Check if all characters are valid pieces
        Set<Character> distinctChars = new HashSet<>();
        for (char c : input.toCharArray()) {
            if (!VALID_PIECES.contains(c)) {
                return false;
            }
            distinctChars.add(c);
        }

        // Check compatibility with game rules: "Please note that duplicates are not
        // allowed in the secret code"
        // The prompt says: "A secret code is then composed of 4 distinct pieces."
        // Usually, in Mastermind, the player guesses must also be valid permutations.
        // It implies player input should also be distinct if the secret code is
        // distinct.
        // However, standard mastermind allows duplicates in guesses sometimes, but here
        // pieces are limited.
        // Let's assume input must also be 4 distinct pieces.
        if (distinctChars.size() != CODE_LENGTH) {
            return false;
        }

        return true;
    }

    private static int countWellPlaced(String secret, String attempt) {
        int count = 0;
        for (int i = 0; i < CODE_LENGTH; i++) {
            if (secret.charAt(i) == attempt.charAt(i)) {
                count++;
            }
        }
        return count;
    }

    private static int countMisplaced(String secret, String attempt) {
        int count = 0;
        for (int i = 0; i < CODE_LENGTH; i++) {
            char c = attempt.charAt(i);
            if (secret.charAt(i) != c && secret.indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }
}
