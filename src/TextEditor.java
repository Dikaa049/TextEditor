import java.util.Scanner;
import java.util.Stack;

public class TextEditor {
    private static String text = "";
    private static Stack<String> undoStack = new Stack<>();
    private static Stack<String> redoStack = new Stack<>();
    public static void show() {
        System.out.println("Current Text: \"" + text + "\"");
    }

    public static void write(String newText) {
        undoStack.push(text);
        text += newText;
        redoStack.clear();
    }

    public static void undo() {
        if (!undoStack.isEmpty()) {
            redoStack.push(text);
            text = undoStack.pop();
        } else {
            System.out.println("Tidak bisa undo!");
        }
    }

    public static void redo() {
        if (!redoStack.isEmpty()) {
            undoStack.push(text);
            text = redoStack.pop();
        } else {
            System.out.println("Tidak bisa redo!");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String command;

        System.out.println("===== TEXT EDITOR =====");
        System.out.println("Command: write <text>, undo, redo, show, exit");

        while (true) {
            System.out.print("> ");
            command = input.nextLine();

            if (command.equalsIgnoreCase("exit")) break;

            if (command.startsWith("write ")) {
                String newText = command.substring(6);
                write(newText);
            }
            else if (command.equalsIgnoreCase("undo")) {
                undo();
            }
            else if (command.equalsIgnoreCase("redo")) {
                redo();
            }
            else if (command.equalsIgnoreCase("show")) {
                show();
            }
            else {
                System.out.println("Command tidak dikenal!");
            }
        }

        input.close();
    }
}
