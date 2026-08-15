import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

enum StringAction {
    ReadAll, WriteLine, ReadLastLine, WipeFile, EndProgram
}

public class TerminalColors {
    public static final String ANSI_RESET = "\u001B[0m";

    // Text colors
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";
}

void main() {
    File storageFile = new File("YourText.txt");

    try {
        storageFile.createNewFile();
    } catch (IOException e) {
        IO.println("Could not create file: " + e.getMessage());
    }

    while (true) {
        clearScreen();
        IO.println(TerminalColors.ANSI_GREEN + "Welcome to J_W_I_'s General Purpose Text File Manipulator. Please choose an option below." + TerminalColors.ANSI_RESET);

        String chosenOptionStr = IO.readln(TerminalColors.ANSI_BLUE + "ReadAll, WriteLine, ReadLastLine, WipeFile, EndProgram: " + TerminalColors.ANSI_RESET);

        StringAction chosenAction = StringAction.valueOf(chosenOptionStr);

        switch (chosenAction) {
            case WriteLine -> {
                IO.println(TerminalColors.ANSI_YELLOW + "The last line you wrote was: " + TerminalColors.ANSI_RESET + readLastLine(storageFile));
                String input = IO.readln(TerminalColors.ANSI_CYAN + "Please input the string you want to add: " + TerminalColors.ANSI_RESET);
                writeLine(storageFile, input);

                IO.println(TerminalColors.ANSI_PURPLE + "Press enter to continue... " + TerminalColors.ANSI_RESET);

                IO.readln();
            }
            case ReadAll -> {
                String[] allLines = readAllLines(storageFile);
                IO.println(TerminalColors.ANSI_YELLOW + "Lines found are: " + TerminalColors.ANSI_RESET);
                for (String line : allLines) {
                    IO.println(line);
                }

                IO.println(TerminalColors.ANSI_PURPLE + "Press enter to continue... " + TerminalColors.ANSI_RESET);

                IO.readln();
            }
            case WipeFile -> {
                wipeFile(storageFile);
                IO.println(TerminalColors.ANSI_RED + "File wiped." + TerminalColors.ANSI_RESET);

                IO.println(TerminalColors.ANSI_PURPLE + "Press enter to continue... " + TerminalColors.ANSI_RESET);

                IO.readln();
            }
            case ReadLastLine -> {
                IO.println(TerminalColors.ANSI_YELLOW + "The last line you wrote was: " + TerminalColors.ANSI_RESET + readLastLine(storageFile));

                IO.println(TerminalColors.ANSI_PURPLE + "Press enter to continue... " + TerminalColors.ANSI_RESET);

                IO.readln();
            }
            case EndProgram -> {
                IO.println(TerminalColors.ANSI_RED + "Thank you for using my program! See you next time." + TerminalColors.ANSI_RESET);
                return;
            }
        }
    }
}

String[] readAllLines(File storageFile) {
    try (
        FileReader rd = new FileReader(storageFile);
        BufferedReader reader = new BufferedReader(rd)
    ) {
        // Reader readAllLines returns a list which we need to convert to an array
        return reader.readAllLines().toArray(String[]::new);
    } catch (IOException e) {

    }
    return new String[]{""};
}

String readLastLine(File storageFile) {
    try (
        FileReader rd = new FileReader(storageFile);
        BufferedReader reader = new BufferedReader(rd)
    ) {
        String line;
        String lastReadLine = null;
        while ((line = reader.readLine()) != null) {
            lastReadLine = line;
        }
        return lastReadLine;
    } catch (IOException e) {

    }
    return "";
}

void wipeFile(File storageFile) {
    try (
        FileWriter wr = new FileWriter(storageFile, false);
        BufferedWriter writer = new BufferedWriter(wr)
    ) {
        writer.write("");
    } catch (IOException e) {

    }
}


void writeLine(File storageFile, String str) {
    try (
        FileWriter wr = new FileWriter(storageFile, true);
        BufferedWriter writer = new BufferedWriter(wr)
    ) {
        writer.write(str);
        writer.newLine();
    } catch (IOException e) {

    }
}

boolean convertStringToBool(String str) {
    return switch (str.toLowerCase()) {
        case "yes", "true" -> true;
        case "false", "no" -> false;
        default -> throw new IllegalStateException("Invalid input");
    };
}

void clearScreen() {
    IO.print("\033[H\033[2J");
    System.out.flush();;
}