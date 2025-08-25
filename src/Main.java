import java.util.HashMap;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        String text = "";
        try (Scanner scanner = new Scanner(System.in)) {
            text = scanner.nextLine();
        }
        String[] data = text.split(";");
        String[] words = data[0].split(" ");
        Pattern p = Pattern.compile("\\d+");
        Matcher m = p.matcher(data[1]);
        int num = Integer.parseInt(m.find() ? m.group() : "0");
        HashMap<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }
        for (String word : wordCount.keySet()) {
            if (wordCount.get(word) == num) {
                System.out.println(word);
            }
        }
    }
}
