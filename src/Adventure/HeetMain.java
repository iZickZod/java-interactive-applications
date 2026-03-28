package Adventure;
import java.util.Scanner;
public class HeetMain {
    public static void main(String[] args) throws InterruptedException{
        //Isaac Sodimu i made the story and made sure the username and age were added
        //and also added health to know the status of the user
        Scanner input = new Scanner(System.in);

        //constant values
        //DAMAGEMAX lower is better
        int damageMax1 = 35;
        int damageMax2 = 50;
        int damageMax3 = 65;
        //PLANTLUCK higher is better
        final int PLANTLUCK1 = 80;
        final int PLANTLUCK2 = 70;
        final int PLANTLUCK3 = 60;
        //INVENTORYSLOTS higher is better
        int inventorySlots1 = 4;
        int inventorySlots2 = 5;
        int inventorySlots3 = 6;
        // Displaying backstory to the game and the users instructions
        GameMenus.PrintTitle();

        //Character creation
        //James Woody
        //Create a Player object
        //ask user for the player's name
        System.out.print("Enter your name: ");
        String playerName = input.next();
        Player player = new Player(playerName);
        Thread.sleep(2000);
        System.out.println("Riiiight " + player.playerName + " that's what it was.");
        Thread.sleep(2000);
        System.out.print("\n");
        //ask the player to roll for game modifiers luck
        GameMenus.RollForArmorLuck();

        //asks the player to pick an armor case, thus giving the illusion of choice
        int playerArmorCase = input.nextInt();
        while (playerArmorCase < 1 || playerArmorCase > 3) {
            System.out.print("Try again. Select an armor case by entering a whole number 1 - 3: ");
            playerArmorCase = input.nextInt();
        }

        System.out.print("\n");
        System.out.print("Great choice! ");
        Thread.sleep(1000);
        System.out.println("...maybe. Lets see what you have.");
        Thread.sleep(2000);
        //the player has selected a case, damageLuck is calculated at random based on luck
        //generates a random number 1-3 for armor strength
        int randomInt = (int) (Math.random() * 2);
        randomInt += 1;
        //player armor is determined and displayed to user
        if (randomInt == 1) {
            player.damageLuck = damageMax1;
            System.out.println("Nice, Level 3 armor. The max damage you can take is " + player.damageLuck);
        }else if (randomInt == 2) {
            player.damageLuck = damageMax2;
            System.out.println("Ok not too bad, Level 2 armor. The max damage you can take is " + player.damageLuck);
        }else if (randomInt == 3) {
            player.damageLuck = damageMax3;
            System.out.println("Ah.. hardcore mode, Level 1 armor. The max damage you can take is " + player.damageLuck);
        }else {
            player.damageLuck = damageMax2;
            System.out.println("Ok not too bad, Level 2 armor. The max damage you can take is " +player.damageLuck);
        }

        //ask the player to roll for luck on finding plants
        GameMenus.RollForPlantLuck();

        int playerBookCase = input.nextInt();
        while (playerBookCase < 1 || playerBookCase > 3) {
            System.out.print("Try again. Select a book by entering a whole number 1 - 3: ");
            playerBookCase = input.nextInt();
        }

        Thread.sleep(2000);
        randomInt = (int) (Math.random() * 2);
        randomInt += 1;
        //player book / plant luck is determined and displayed to user
        if (randomInt == 1) {
            player.plantLuck = PLANTLUCK1;
            System.out.println("Nice, advanced book. With this you should find the right plant " + player.plantLuck + "%");
        }else if (randomInt == 2) {
            player.plantLuck = PLANTLUCK2;
            System.out.println("Decent, average book. With this you should find the right plant " + player.plantLuck + "%");
        }else if (randomInt == 3) {
            player.plantLuck = PLANTLUCK3;
            System.out.println("Ok its missing some pages.. With this you might find the right plant " + player.plantLuck + "%");
        }else {
            player.plantLuck = PLANTLUCK2;
            System.out.println("Decent, average book. With this you should find the right plant " + player.plantLuck + "%");
        }

        int randomNumber = (int) (Math.random() * 2);
        randomNumber += 1;

        if (randomNumber == 1) {
            player.inventorySpace = inventorySlots1;
        }else if (randomNumber == 2) {
            player.inventorySpace = inventorySlots2;
        }else if (randomNumber == 3) {
            player.inventorySpace = inventorySlots3;
        }else {
            player.inventorySpace = inventorySlots2;
        }

        System.out.print("\n");
        Thread.sleep(2000);
        System.out.println("Oh one last thing.");
        Thread.sleep(2000);
        System.out.println("Have my backpack, it will make carrying your stuff much easier.");
        Thread.sleep(2000);
        System.out.println("**You take the backpack and notice it has " + player.inventorySpace + " inventory spaces**");
        System.out.print("\n");

        Player.createPlayerInventory(player.inventorySpace);

        //random chance for player to receive random buff at start of game
        if (Player.randomAbility() >= 1) {
            switch(Player.pickAbility()) {

                case 0: //additional health for the player
                    System.out.println("CONGRATS! you  unlocked an ability!");
                    System.out.println("You go a health buff");
                    player.health += 50;
                    System.out.println("Your new additional hp is " + player.health);
                    break;
                case 1:
                    System.out.println("CONGRATS! you  unlocked an ability!");
                    System.out.println("You go a luck ability! ");
                    player.damageLuck = player.damageLuck - 20;
                    System.out.println("You cant take no more than " + player.damageLuck + " damage per hit");
                    //decreases the max damage a player can take in an attack by 20
                    break;
                case 2:
                    System.out.println("CONGRATS! you  unlocked an ability!");
                    System.out.println("You have got more room in your inventory (+1)! ");
                    player.inventorySpace += 1;
                    break;
                //adds and extra inventory slot for player

            }

        }

        // to start the game
        Location game = new Location(player, player.inventorySpace);
        game.startGame();

        //James Woody
        //last stage of game
        //take player to lab to create vaccine



        System.out.println("Congrats! You have shipped the HEET virus vaccine from the lab!");




//dont touch these
    }
}

