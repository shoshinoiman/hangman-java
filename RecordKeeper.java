import java.io.*;
import java.nio.charset.StandardCharsets;

/** שומר בקובץ את מספר הניסיונות המינימלי עד כה. */
public class RecordKeeper {
    private final File file;

    public RecordKeeper(String fileName) {
        file = new File(fileName);
    }

    /** מחזיר את השיא השמור, או Integer.MAX_VALUE אם עדיין אין שיא. */
    public int read() throws IOException {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line = reader.readLine();
            return line == null ? Integer.MAX_VALUE : Integer.parseInt(line.trim());
        } catch (FileNotFoundException e) {
            if (file.exists()) {
                throw e; // הקובץ קיים אך לא ניתן לקריאה
            }
            return Integer.MAX_VALUE; // משחק ראשון
        } catch (NumberFormatException e) {
            return Integer.MAX_VALUE; // תוכן לא תקין - יוחלף בשיא חדש
        }
    }

    public void write(int attempts) throws IOException {
        try (Writer writer = new OutputStreamWriter(
                new FileOutputStream(file), StandardCharsets.UTF_8)) {
            writer.write(String.valueOf(attempts));
        }
    }
}
