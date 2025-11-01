import java.io.*;
import java.util.*;

public class Lab41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // користувач вводить назви файлів
            System.out.print("Enter the name of the file containing the list of words: ");
            String wordsFileName = sc.nextLine();

            System.out.print("Enter the name of the text file for searching: ");
            String textFileName = sc.nextLine();

            System.out.print("Enter the name of the output file: ");
            String outputFileName = sc.nextLine();

            // зчитування слів для пошуку
            List<String> searchWords = readWordsFromFile(wordsFileName);

            // зчитування тексту, у якому здійснюється пошук
            List<String> textWords = readWordsFromFile(textFileName);

            // підрахунок кількості входжень
            Map<String, Integer> occurrences = new HashMap<>();
            for (String word : searchWords) {
                int count = 0;
                for (String textWord : textWords) {
                    if (word.equalsIgnoreCase(textWord)) {
                        count++;
                    }
                }
                occurrences.put(word, count);
            }

            // виведення відсортованого списку з кількістю входжень
            System.out.println("\n=== Word occurrences in the text ===");
            occurrences.entrySet().stream()
                    .sorted(Map.Entry.comparingByKey())
                    .forEach(entry -> System.out.println(entry.getKey() + " -> " + entry.getValue()));

            // створення множини унікальних слів з тексту
            Set<String> uniqueWords = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
            uniqueWords.addAll(textWords);

            // запис унікальних відсортованих слів у вихідний файл
            try (PrintWriter writer = new PrintWriter(new FileWriter(outputFileName))) {
                for (String word : uniqueWords) {
                    writer.println(word);
                }
            }

            System.out.println("\nUnique sorted words have been written to file: " + outputFileName);

        } catch (IOException e) {
            System.out.println("Error while reading or writing files: " + e.getMessage());
        }

        sc.close();
    }

    // метод для зчитування слів з файлу
    private static List<String> readWordsFromFile(String fileName) throws IOException {
        List<String> words = new ArrayList<>();
        try (Scanner fileScanner = new Scanner(new File(fileName))) {
            while (fileScanner.hasNext()) {
                // вилучаємо розділові знаки і приводимо до нижнього регістру
                String word = fileScanner.next().replaceAll("[^a-zA-Zа-яА-ЯіІїЇєЄ0-9]", "").toLowerCase();
                if (!word.isEmpty()) {
                    words.add(word);
                }
            }
        }
        return words;
    }
}
