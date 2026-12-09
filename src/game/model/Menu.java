package game.model;

import java.util.Scanner;

public class Menu {
    Scanner scanner = new Scanner(System.in);
    int option = 0;
    while (option != 3){
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Play");
        System.out.println("2. Character Sheet");
        System.out.println("3. Exit");
        System.out.println("Option: ");

        option = scanner.nextInt();


    }
}
