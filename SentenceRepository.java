import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/** קורא את המשפטים מהקובץ וממיין אותם במפה לפי דרגת קושי. */
public class SentenceRepository {
    public static final int EASY = 1;
    public static final int MEDIUM = 2;
    public static final int HARD = 3;

    private final Map<Integer, List<String>> byLevel = new HashMap<>();

    public SentenceRepository(String fileName) throws IOException {
        for (int level = EASY; level <= HARD; level++) {
            byLevel.put(level, new ArrayList<>());
        }
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(fileName), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                add(line.replace("\uFEFF", "").trim());
            }
        }
    }

    /** האורך כולל רווחים: עד 8 - נמוך, 9 עד 15 - בינוני, 16 עד 20 - גבוה. */
    private void add(String sentence) {
        int length = sentence.length();
        if (length == 0 || length > 20) {
            return;
        }
        int level = length <= 8 ? EASY : length <= 15 ? MEDIUM : HARD;
        byLevel.get(level).add(sentence);
    }

    public boolean hasSentences(int level) {
        return !byLevel.get(level).isEmpty();
    }

    public String randomSentence(int level, Random random) {
        List<String> list = byLevel.get(level);
        return list.get(random.nextInt(list.size()));
    }
}
