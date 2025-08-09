package src.pl.coderslab;

import org.apache.commons.lang3.StringUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class TaskManagerSimple {
    static String[][] tasks;

    public static void main(String[] args) {
        loadTasks("tasks.csv");
        System.out.println("Nacteno " + tasks.length + " ukolu.");

        Scanner scanner = new Scanner(System.in);
        while (true) {
            printOptions();
            String input = scanner.nextLine();
            switch (input) {
                case "add":
                    addTask(scanner);
                    break;
                case "remove":
                    removeTask(scanner);
                    break;
                case "list":
                    listTasks();
                    break;
                case "exit":
                    saveTasks("tasks.csv");
                    System.out.println(ConsoleColors.RED + "Bye bye." + ConsoleColors.RESET);
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    public static void loadTasks(String fileName) {
        File file = new File(fileName);
        int lineCount = 0;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                scanner.nextLine();
                lineCount++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Soubor nebyl nalezen.");
        }

        tasks = new String[lineCount][];
        try (Scanner scanner = new Scanner(file)) {
            int index = 0;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                tasks[index++] = line.split(",\\s*");
            }
        } catch (FileNotFoundException e) {
            System.out.println("Soubor nebyl nalezen.");
        }
    }

    private static void saveTasks(String fileName) {
        try (FileWriter writer = new FileWriter(fileName)) {
            for (String[] task : tasks) {
                String line = String.join(", ", task);
                writer.write(line + System.lineSeparator());
                System.out.println(ConsoleColors.GREEN + "Uloženo: " + line + ConsoleColors.RESET);
            }
        } catch (IOException e) {
            System.out.println(ConsoleColors.RED + "Chyba při ukládání souboru." + ConsoleColors.RESET);
        }
    }

    private static void listTasks() {
        System.out.println("Zde jsou vaše úkoly:");
        for (int i = 0; i < tasks.length; i++) {
            System.out.print(i + ": ");
            for (int j = 0; j < tasks[i].length; j++) {
                System.out.print(tasks[i][j]);
                if (j < tasks[i].length - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
        }
    }

    private static void addTask(Scanner scanner) {
        System.out.println("Zadej popis úkolu:");
        String description = scanner.nextLine();

        System.out.println("Zadej datum splnění (např. 2025-07-15):");
        String dueDate = scanner.nextLine();

        System.out.println("Je úkol důležitý? (true/false):");
        String important = scanner.nextLine();

        String[][] newTasks = new String[tasks.length + 1][3];
        for (int i = 0; i < tasks.length; i++) {
            newTasks[i] = tasks[i];
        }

        newTasks[tasks.length] = new String[]{description, dueDate, important};
        tasks = newTasks;

        System.out.println("Úkol byl přidán.");
    }

    private static void removeTask(Scanner scanner) {
        System.out.println("Zadej číslo úkolu, který chceš odstranit:");
        String input = scanner.nextLine();

        if (!StringUtils.isNumeric(input)) {
            System.out.println("Zadaná hodnota není číslo.");
            return;
        }

        int index = Integer.parseInt(input);
        if (index < 0 || index >= tasks.length) {
            System.out.println("Neplatný index.");
            return;
        }

        String[][] newTasks = new String[tasks.length - 1][];
        for (int i = 0, j = 0; i < tasks.length; i++) {
            if (i != index) {
                newTasks[j++] = tasks[i];
            }
        }
        tasks = newTasks;
        System.out.println("Úkol byl odstraněn.");
    }

    private static void printOptions() {
        System.out.println(ConsoleColors.BLUE_BOLD + "\nDostupné možnosti:" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.YELLOW + "add" + ConsoleColors.RESET + "     – přidá nový úkol");
        System.out.println(ConsoleColors.YELLOW + "remove" + ConsoleColors.RESET + "  – odstraní úkol podle čísla");
        System.out.println(ConsoleColors.YELLOW + "list" + ConsoleColors.RESET + "    – vypíše všechny úkoly");
        System.out.println(ConsoleColors.YELLOW + "exit" + ConsoleColors.RESET + "    – ukončí program a uloží změny");
        System.out.print(ConsoleColors.GREEN + "\nZadej příkaz: " + ConsoleColors.RESET);
    }
}





