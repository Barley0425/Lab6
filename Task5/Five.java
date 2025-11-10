import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Five {
    public static void main(String[] args) {
        String fileName = "C:\\Users\\XE\\Desktop\\Lab6\\Task5\\text.txt";

        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(fileName));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File \"" + fileName + "\" not found.");
        } catch (IOException e) {
            System.out.println("Failed to read file \"" + fileName + "\".");
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                }
            } catch (IOException e) {
                // Игнорируем тк это уже завершение программы
            }
        }
    }
}
