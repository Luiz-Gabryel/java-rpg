
package game.model;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    Scanner scanner = new Scanner(System.in);
    int option;

    public void showMenu(ArrayList<Player> players) {
        while (option != 3) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Play");
            System.out.println("2. Character Sheet");
            System.out.println("3. Exit");
            System.out.println("Option: ");

            option = scanner.nextInt();

            switch (option) {
                case 1:
                    System.out.println("Starting game...");
                    break;

                case 2:
                    System.out.println("Opening character sheet...");
                    System.out.println(players.get(0).ficha());
                    break;

                case 3:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}
