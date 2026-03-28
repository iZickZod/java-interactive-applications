package Adventure;

public class GameMenus {
    public static void PrintTitle() throws InterruptedException{
        // Displaying backstory to the game and the users instructions
        Thread.sleep(2000);
        System.out.println("After contact with an alien seeking help from Earth,");
        Thread.sleep(5000);
        System.out.println("a mysterious virus known as HEET has spread across the world, infecting nearly everyone.");
        Thread.sleep(5000);
        System.out.println("The symptoms include enhanced hearing, bloodshot eyes, excessive sweating, and intense hunger—have left humanity in chaos.");
        Thread.sleep(5000);
        System.out.println("You’ve been infected but discovered you’re immune.");
        Thread.sleep(5000);
        System.out.println("Now, it’s up to you to find rare plants that hold the key to a cure");
        Thread.sleep(5000);
        System.out.println("and save humanity from this deadly outbreak.");
        Thread.sleep(3000);
        System.out.print("The world is counting on you");
        Thread.sleep(3000);
        System.out.print(".");
        Thread.sleep(2000);
        System.out.print(" .");
        Thread.sleep(2000);
        System.out.print(" . ");
        Thread.sleep(2000);
        System.out.print("\n");
        System.out.print("What was your name again?");
        System.out.println("\n");
        Thread.sleep(3000);
    }

    public static void RollForArmorLuck() throws InterruptedException {
        //ask the player to roll for game modifiers luck
        System.out.println("Now then, lets get you some protective armor.");
        Thread.sleep(2000);
        System.out.print("Good news! ");
        Thread.sleep(1000);
        System.out.println("I have 3 cases of armor for you to select from.");
        Thread.sleep(2000);
        System.out.print("Also, ");
        Thread.sleep(1000);
        System.out.print("BAD ");
        Thread.sleep(500);
        System.out.println("NEWS");
        Thread.sleep(2000);
        System.out.println("In all the excitement I lost a few keys and only have 1 left!");
        Thread.sleep(2000);
        System.out.println("I hope you are feeling lucky!");
        Thread.sleep(2000);
        System.out.println("Pick a case to open!");
        Thread.sleep(2000);
        System.out.print("\n");
        System.out.print("Enter a number 1 - 3: ");
    }

    public static void RollForPlantLuck() throws InterruptedException {
        //ask the player to roll for luck on finding plants
        System.out.println("\n");
        Thread.sleep(2000);
        System.out.print("Listen, ");
        Thread.sleep(2000);
        System.out.println("I'm no plant expert nor am I a librarian.");
        Thread.sleep(2000);
        System.out.println("However, I do have some books to help you identify plants you need to collect.");
        Thread.sleep(2000);
        System.out.println("The only catch is you can only bring 1 book with you.");
        Thread.sleep(2000);
        System.out.print("For um... ");
        Thread.sleep(2000);
        System.out.println("reasons.");
        Thread.sleep(2000);
        System.out.print("\n");
        System.out.print("Pick a book! Enter a number 1 - 3: ");

    }

}


