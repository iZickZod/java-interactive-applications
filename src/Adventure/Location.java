package Adventure;
//Winstons Class

import java.util.Scanner;
public class Location {
    public Player player;
    public Camp camp;
    public Jungle jungle;
    public TheLab lab;
    public String[] inventory;
    // constructor to get inventory space and player
    public Location(Player player, int inventorySpace) {
        this.player = player;


        this.inventory = new String[inventorySpace];


        this.camp = new Camp(player, this.inventory);
        this.jungle = new Jungle(player, this.inventory);
        this.lab = new TheLab(player);
    }
    public void startGame() throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        boolean gameRunning = true;
        while (gameRunning) {
            // location options
            System.out.println("\nWhere would you like to go?");
            System.out.println("1. Camp");
            System.out.println("2. Jungle");
            System.out.println("3. Lab");
            System.out.println("4. Exit Game");
            // get the player's choice
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    camp.enterCamp();  // go to the camp
                    break;
                case 2:
                    jungle.enterJungle();  // go to the jungle
                    break;
                case 3:
                    TheLab.enterTheLab();
                    break;
                case 4:
                    System.out.println("Exiting the game...");
                    gameRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        System.out.println("Thanks for playing!");
    }
}



