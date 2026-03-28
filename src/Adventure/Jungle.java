package Adventure;
import java.util.Scanner;
//Winston made the jungle
public class Jungle {
    public Player player;
    public String[] inventory;
    public boolean firstTimeInJungle = true;
    public Jungle(Player player, String[] inventory) {
        this.player = player;
        this.inventory = inventory;
    }
    // method once player enters the jungle
    public void enterJungle() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n--- You have entered the heart of the Amazon Jungle ---");
        System.out.println("The air is thick with humidity. Vines dangle from towering trees, and unseen creatures stir in the shadows.");
        System.out.println("As you push forward, your path is blocked by a tangle of thick vines.");

        if (firstTimeInJungle) {
            System.out.println("There is a blockage in your path. You'll need a knife to get through.");
            if (hasItem("Knife")) {
                System.out.println("You use the knife to cut through the blockage.");
                firstTimeInJungle = false;
            } else {
                System.out.println("You don't have a knife! You can't get past the blockage.");
                return;
            }
        }
        boolean stayInJungle = true;
        while (stayInJungle) {
            System.out.println("\nWhat would you like to do?");
            System.out.println("1. Search for plants");
            System.out.println("2. Check inventory");
            System.out.println("3. Go back to Camp");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    searchJungle();
                    break;
                case 2:
                    displayInventory();
                    break;
                case 3:
                    System.out.println("Returning to the camp...");
                    stayInJungle = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please choose again.");
            }
        }
    }
    // method for searching the jungle... monsters added
    public void searchJungle() {

        double encounterChance = Math.random();
        if (encounterChance < 0.4) { // 40% chance of encountering a monster
            System.out.println("A monster has appeared! You must decide whether to fight or escape.");
            monsterEncounter();
        } else {
            System.out.println("You found a rare plant!");
            addItemToInventory("Plant");
        }
    }
    // method when encountering a monster
    public void monsterEncounter() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("A monster has appeared! What would you like to do?");

        System.out.println("1. Fight the monster");
        // to only show flare gun option if they have it in their inventory
        if (hasItem("Flare Gun (Single Use)")) {
            System.out.println("2. Use Flare Gun (Instant Kill)");
            System.out.println("3. Run away");
        } else {
            System.out.println("2. Run away");
        }
        int choice = scanner.nextInt();
        // check if the player has a flare gun
        if (hasItem("Flare Gun (Single Use)")) {
            switch (choice) {
                case 1:
                    fightMonster();  // regular fight
                    break;
                case 2:
                    useFlareGun();  // flare gun fight
                    break;
                case 3:
                    System.out.println("You managed to escape the monster and returned to safety.");
                    break;
                default:
                    System.out.println("Invalid choice. The monster attacks while you hesitate!");
                    player.health -= 20;
                    System.out.println("You took 20 damage. Your current health is: " + player.health);
                    break;
            }
        } else {

            switch (choice) {
                case 1:
                    fightMonster();
                    break;
                case 2:
                    System.out.println("You managed to escape the monster and returned to safety.");
                    break;
                default:
                    System.out.println("Invalid choice. The monster attacks while you hesitate!");
                    player.health -= 20;
                    System.out.println("You took 20 damage. Your current health is: " + player.health);
                    break;
            }
        }
    }
    // method to fight a monster
    public void fightMonster() {
        System.out.println("You engage the monster in battle!");
        double fightOutcome = Math.random();
        if (fightOutcome < 0.5) {
            System.out.println("You defeated the monster!");

            addItemToInventory("Monster Trophy");
        } else {

            player.health -= player.damageLuck;
            if (player.health <= 0) {
                System.out.println("You have been defeated by the monster...");

            }
        }
    }
    // method to use the flare gun and instantly kill the monster
    public void useFlareGun() {
        if (hasItem("Flare Gun (Single Use)")) {
            System.out.println("You use the Flare Gun! The monster is instantly killed.");
            removeItemFromInventory("Flare Gun (Single Use)");  // Remove the flare gun from inventory
        } else {
            System.out.println("You do not have a Flare Gun.");
        }
    }
    // method to check if player has an item
    public boolean hasItem(String itemName) {
        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] != null && inventory[i].equals(itemName)) {
                return true;
            }
        }
        return false;
    }
    // method to remove an item from the player's inventory
    public void removeItemFromInventory(String item) {
        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] != null && inventory[i].equals(item)) {
                inventory[i] = null;
                System.out.println(item + " has been removed from your inventory.");
                return;
            }
        }
    }
    // method to add an item to the player's inventory
    public void addItemToInventory(String item) {
        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] == null) {
                inventory[i] = item;
                System.out.println(item + " has been added to your inventory.");
                return;
            }
        }
        System.out.println("Inventory is full, cannot add " + item);
    }
    // method to display the player's inventory
    public void displayInventory() {
        System.out.print("Your inventory: ");
        for (String item : inventory) {
            if (item != null) {
                System.out.print(item + " ");
            }
        }
        System.out.println();
    }
}

