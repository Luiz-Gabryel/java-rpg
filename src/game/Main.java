package game;

import game.model.Player;
import game.model.Menu;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Player> players = new ArrayList<>();

        if (players.isEmpty()){
            System.out.println("Generating player " + (players.size()+1)+ "...");

            System.out.println("Name: ");
            String name = scanner.nextLine();

            System.out.println("Age: ");
            int age = scanner.nextInt();
            scanner.nextLine();


            System.out.println("Race: ");
            for (int i = 0; i < Player.RACES.length; i++) {
                System.out.println((i + 1) + ". " + Player.RACES[i]);
            }
            int choice = 0;
            while (choice < 1 || choice > Player.RACES.length) {
                System.out.print("Choose your race: ");
                choice = scanner.nextInt();
            }
            String race = Player.RACES[choice - 1];
            players.add(new Player(name, age, race));

        } else {
            System.out.println("Character found!");
        }


        Menu menu = new Menu();
        menu.showMenu(players);

    }
}
