import java.util.*;

/** מצב של משחק אחד: המשפט, האותיות שנוחשו ומספר הניסיונות. */
public class Game {
    private final String sentence;
    private final Set<Character> guessed = new HashSet<>();
    private int attempts;

    public Game(String sentence) {
        this.sentence = sentence;
    }

    /** מחזיר false אם האות כבר נוחשה (ואז לא נספר ניסיון). */
    public boolean guess(char letter) {
        if (!guessed.add(normalize(letter))) {
            return false;
        }
        attempts++;
        return true;
    }

    /** אותיות סופיות נחשבות כמו הרגילות, ואין הבדל בין אות גדולה לקטנה. */
    private static char normalize(char c) {
        switch (c) {
            case 'ך': return 'כ';
            case 'ם': return 'מ';
            case 'ן': return 'נ';
            case 'ף': return 'פ';
            case 'ץ': return 'צ';
            default: return Character.toLowerCase(c);
        }
    }

    private boolean isRevealed(char c) {
        return !Character.isLetter(c) || guessed.contains(normalize(c));
    }

    public String display() {
        StringBuilder result = new StringBuilder();
        for (char c : sentence.toCharArray()) {
            result.append(isRevealed(c) ? c : '_').append(' ');
        }
        return result.toString().trim();
    }

    public boolean isSolved() {
        for (char c : sentence.toCharArray()) {
            if (!isRevealed(c)) {
                return false;
            }
        }
        return true;
    }

    public int getAttempts() {
        return attempts;
    }
}
