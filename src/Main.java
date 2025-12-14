import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in); //

        ArrayList<String> list = new ArrayList<>();
        boolean done = false;

        while (!done) {
            displayList(list); // show list with numbers

            String cmd = SafeInput.getRegExString(in,
                    "\nMenu:\n[A] - Add\n[D] - Delete\n[I] - Insert\n[P] - Print\n[Q] - Quit\nChoose: ",
                    "[AaDdIiPpQq]");

            switch (cmd.toUpperCase()) {
                case "A":
                    addItem(list, in);
                    break;
                case "D":
                    deleteItem(list, in);
                    break;
                case "I":
                    insertItem(list, in);
                    break;
                case "P":
                    displayList(list);
                    break;
                case "Q":
                    if (SafeInput.getYNConfirm(in, "Are you sure you want to quit?")) {
                        done = true;
                    }
                    break;
            }
        }

        System.out.println("Goodbye!");
    }

    private static void addItem(ArrayList<String> list, Scanner in) {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to add:");
        list.add(item);
    }

    private static void deleteItem(ArrayList<String> list, Scanner in) {
        if (list.size() == 0) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }

        displayList(list);
        int choice = SafeInput.getRangedInt(in,
                "Enter item number to delete:", 1, list.size());
        list.remove(choice - 1);
        System.out.println("Item deleted.");
    }

    private static void insertItem(ArrayList<String> list, Scanner in) {
        int position = SafeInput.getRangedInt(in,
                "Enter position to insert at (1 to " + (list.size() + 1) + "):",
                1, list.size() + 1);

        String item = SafeInput.getNonZeroLenString(in, "Enter item to insert:");
        list.add(position - 1, item);
        System.out.println("Item inserted.");
    }

    private static void displayList(ArrayList<String> list) {
        System.out.println("\nCurrent List:");
        if (list.size() == 0) {
            System.out.println("[empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%3d: %s\n", i + 1, list.get(i));
            }
        }
    }
}