package Adventure;
import java.util.Scanner;
//James Woody
//Contains information of the player character
//Game modifiers, name, health, and inventory
public class Player {
    Scanner input = new Scanner(System.in);

    String playerName;
    //Initialized at 100
    int health = 100;
    //damageLuck, plantLuck, inventorySpace based on player dice roll at game start
    int damageLuck;
    int plantLuck;
    int inventorySpace;

    public Player(String newPlayerName) {
        this.playerName = newPlayerName;
    }

    public static String[] createPlayerInventory(int inventorySize) {
        //creates the array to store player stats and inventory
        String [] playerStats = new String [inventorySize];
        return playerStats;

    }

    public static int randomAbility() {
        //gives player a random chance to receive an ability
        //returns a random number 0 - 100
        int randomNumber = (int) (Math.random() * 100);
        return randomNumber;

    }

    public static int pickAbility() {
        //determine which ability buff the player will receive
        //returns a random number 0 - 2
        int randomNumber = (int) (Math.random() * 2);
        return randomNumber;

    }

}

