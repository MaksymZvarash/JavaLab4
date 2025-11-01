import java.io.*;
import java.util.*;

public class Lab42 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // отримуємо шлях до файлу з консолі
            File inputFile = getExistingInputFile(sc);

            // підрахунок кількості слів у вхідному файлі
            int wordCount = countWordsInFile(inputFile);

            // виводимо результат на консоль
            System.out.println("\nFile name: " + inputFile.getName());
            System.out.println("Word count: " + wordCount);

            // обробка вихідного файлу
            File outputFile = getOutputFile(sc);

            // запис результату у вихідний файл (буферизовано)
            writeResultToFile(outputFile, inputFile.getName(), wordCount, sc);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }

    // метод перевірки існування вхідного файлу
    private static File getExistingInputFile(Scanner sc) {
        while (true) {
            System.out.print("Enter the path to the input text file: ");
            String path = sc.nextLine().trim();
            File file = new File(path);
            if (file.exists() && file.isFile()) {
                return file;
            } else {
                System.out.println("File not found. Please try again.");
            }
        }
    }

    // метод для створення або відкриття вихідного файлу
    private static File getOutputFile(Scanner sc) {
        while (true) {
            System.out.print("Enter the path to the output file: ");
            String path = sc.nextLine().trim();
            File file = new File(path);

            if (!file.exists()) {
                System.out.print("Output file not found. Do you want to create it? (y/n): ");
                String answer = sc.nextLine().trim().toLowerCase();
                if (answer.equals("y")) {
                    try {
                        if (file.createNewFile()) {
                            System.out.println("File created successfully!");
                            return file;
                        } else {
                            System.out.println("Error creating file. Try again.");
                        }
                    } catch (IOException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
            } else {
                return file;
            }
        }
    }

    // метод підрахунку кількості слів у файлі
    private static int countWordsInFile(File file) throws IOException {
        int wordCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // видаляємо зайві пробіли
                line = line.trim();
                if (!line.isEmpty()) {
                    // розділяємо за пробілами
                    String[] words = line.split("\\s+");
                    wordCount += words.length;
                }
            }
        }

        return wordCount;
    }

    // метод запису результату у файл (з можливістю перезапису або допису)
    private static void writeResultToFile(File file, String fileName, int wordCount, Scanner sc) throws IOException {
        boolean append = false;

        System.out.print("Do you want to append to the existing file (y/n)? ");
        String choice = sc.nextLine().trim().toLowerCase();
        if (choice.equals("y")) {
            append = true;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, append))) {
            writer.write("File name: " + fileName);
            writer.newLine();
            writer.write("Word count: " + wordCount);
            writer.newLine();
            writer.write("-------------------------------");
            writer.newLine();
        }

        System.out.println("Results have been written to file: " + file.getAbsolutePath());
    }
}
