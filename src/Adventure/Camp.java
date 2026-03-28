package Adventure;
import java.util.Scanner;
// Winston made the campsite
public class Camp {
    public Player player;
    public String[] inventory;
    public int correctPlantsCollected = 0;  // to track the plants collected
    public Camp(Player player, String[] inventory) {
        this.player = player;
        this.inventory = inventory;
    }
    // method once player enters camp
    public void enterCamp() throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        boolean stayInCamp = true;  // player remains in camp until they choose to leave
        while (stayInCamp) {
            System.out.println("\nWelcome to the Camp, " + player.playerName + "!");
            System.out.println("You have " + countPlants() + " plants in your inventory.");
            System.out.println("\nWhat would you like to do?");
            System.out.println("1. Pick up items");
            System.out.println("2. Check Book for Correct Plants");
            System.out.println("3. Use First Aid Kit (Fully restores health)");
            System.out.println("4. Check inventory");
            System.out.println("5. Leave the camp");

            int choice = scanner.nextInt();  // Get player's choice
            switch (choice) {
                case 1:
                    pickUpItems();  // Player picks up items from the camp
                    break;
                case 2:
                    checkPlants();  // Check if the plants in the inventory are correct
                    break;
                case 3:
                    useFirstAidKit();  // Use First Aid Kit to restore health
                    break;
                case 4:
                    displayInventory();  // Display the current inventory
                    break;
                case 5:
                    System.out.println("Leaving the camp...");
                    stayInCamp = false;  // Exit the camp
                    break;
                default:
                    System.out.println("Invalid choice. Please choose again.");
            }
        }
    }
    // method to allow player to pick up items from camp
    public void pickUpItems() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("What would you like to pick up?");
        System.out.println("1. Shovel");
        System.out.println("2. Knife");
        System.out.println("3. Flare Gun (Single Use)");
        System.out.println("4. First Aid Kit (Single Use)");

        int choice = scanner.nextInt();  // Get player's choice
        switch (choice) {
            case 1:
                addItemToInventory("Shovel");
                break;
            case 2:
                addItemToInventory("Knife");
                break;
            case 3:
                addItemToInventory("Flare Gun (Single Use)");
                break;
            case 4:
                addItemToInventory("First Aid Kit (Single Use)");
                break;
            default:
                System.out.println("Invalid choice. Please choose again.");
        }
    }
    // method to use first aid kit
    public void useFirstAidKit() {
        if (hasItem("First Aid Kit (Single Use)")) {
            System.out.println("Using First Aid Kit. Your health is fully restored.");
            player.health = 100;  // Fully restore health
            removeItemFromInventory("First Aid Kit (Single Use)");  // Remove First Aid Kit from inventory after use
        } else {
            System.out.println("You do not have a First Aid Kit.");
        }
    }
    // method to check plants for correct one
    public void checkPlants() throws InterruptedException {
        boolean foundPlant = false;  // Track if any plants were found in the inventory
        // Loop through the inventory and check each plant
        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] != null && inventory[i].equals("Plant")) {
                foundPlant = true;
                int plantCheck = (int)(Math.random()*100);  // Random check to see if the plant is correct based on your users luck
                // Check if the plant is correct or not
                if (plantCheck < player.plantLuck) {
                    System.out.println("This plant is correct for the vaccine!");
                    correctPlantsCollected++;  // Increase the count of correct plants
                } else {
                    System.out.println("This plant is not correct for the vaccine.");
                }
                // Remove the plant from the inventory after checking
                inventory[i] = null;
            }
        }
        //
        if (!foundPlant) {
            System.out.println("You have no plants to check.");
        } else {
            // to display the current number of correct plants collected
            System.out.println("You have " + correctPlantsCollected + " out of 3 correct plants.");
            // to check if the player has enough plants collected
            if (correctPlantsCollected >= 3) {
                promptToGoToLab();
            }
        }
    }
    // method to prompt the player to go to the lab
    public void promptToGoToLab() throws InterruptedException {
        System.out.println("\nYou have collected all the plants needed to create the vaccine!");
        System.out.println("Head to the lab to create the vaccine and save humanity!");
        TheLab.playTheLab();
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
    // method to check if the player has an item in their inventory
    public boolean hasItem(String itemName) {
        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] != null && inventory[i].equals(itemName)) {
                return true;
            }
        }
        return false;
    }
    // method to count how many plants the player has
    public int countPlants() {
        int plantCount = 0;

        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] != null && inventory[i].equals("Plant")) {
                plantCount++;
            }
        }
        return plantCount;  // Return the number of plants in the inventory
    }
    // method to display the player's inventory
    public void displayInventory() {
        System.out.print("Your inventory: ");

        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] != null) {
                System.out.print(inventory[i] + " ");
            }
        }
        System.out.println();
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
        System.out.println("Your inventory is full. You can't pick up " + item);
    }
}

