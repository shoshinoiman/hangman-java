import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class Main {
    private static final String SENTENCES_FILE = "sentences.txt";
    private static final String RECORD_FILE = "record.txt";

    public static void main(String[] args) {
        Charset charset = System.console() != null
                ? System.console().charset() : StandardCharsets.UTF_8;
        try {
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in, charset));
            PrintStream out = new PrintStream(System.out, true, charset.name());
            play(input, out);
        } catch (FileNotFoundException e) {
            System.out.println("הקובץ לא נמצא או שאינו נגיש: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("שגיאה בקריאה מקובץ או מהמקלדת: " + e.getMessage());
        }
    }

    private static void play(BufferedReader input, PrintStream out) throws IOException {
        SentenceRepository repository = new SentenceRepository(SENTENCES_FILE);

        int level = chooseLevel(input, out, repository);
        if (level == 0) {
            return; // הקלט הסתיים
        }
        Game game = new Game(repository.randomSentence(level, new Random()));

        while (!game.isSolved()) {
            out.println();
            out.println(game.display());
            out.print("הקש אות: ");
            out.flush();
            String line = input.readLine();
            if (line == null) {
                return;
            }
            line = line.trim();
            if (line.length() != 1 || !Character.isLetter(line.charAt(0))) {
                out.println("יש להקיש אות אחת בלבד.");
            } else if (!game.guess(line.charAt(0))) {
                out.println("האות הזו כבר נוחשה.");
            }
        }

        out.println();
        out.println(game.display());
        out.println("ניצחת! מספר הניסיונות: " + game.getAttempts());
        updateRecord(game.getAttempts(), out);
    }

    private static int chooseLevel(BufferedReader input, PrintStream out,
                                   SentenceRepository repository) throws IOException {
        while (true) {
            out.println("בחר דרגת קושי: 1 = נמוך, 2 = בינוני, 3 = גבוה");
            String line = input.readLine();
            if (line == null) {
                return 0;
            }
            line = line.trim();
            if (line.matches("[123]")) {
                int level = Integer.parseInt(line);
                if (repository.hasSentences(level)) {
                    return level;
                }
                out.println("אין משפטים בדרגה זו.");
            } else {
                out.println("בחירה לא תקינה.");
            }
        }
    }

    /** כשל בקובץ השיא לא מבטל את הניצחון, ולכן מטופל כאן בנפרד. */
    private static void updateRecord(int attempts, PrintStream out) {
        RecordKeeper keeper = new RecordKeeper(RECORD_FILE);
        try {
            if (attempts < keeper.read()) {
                out.println("זהו מספר הניסיונות הנמוך ביותר!");
                keeper.write(attempts);
            }
        } catch (IOException e) {
            out.println("לא ניתן לקרוא או לשמור את השיא: " + e.getMessage());
        }
    }
}
