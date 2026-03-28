package Adventure;

import java.util.Scanner;

//James Woody
//This area is the final zone of the game
//The player uses the items collected in other areas to complete a puzzle to win the game
public class TheLab {
    static Scanner input = new Scanner(System.in);
    private Player player;
    public TheLab(Player player) {
        this.player = player;
    }
    public static void enterTheLab() throws InterruptedException{

        System.out.println("Welcome to the Lab!");
        Thread.sleep(2000);
        System.out.println("Here you can process the plants you collected.");
        Thread.sleep(2000);
        System.out.println("If you have enough material you can make your vaccine.");
        Thread.sleep(2000);
        System.out.println("Remember you are still on the clock, work fast!");
        System.out.print("\n");
        Thread.sleep(1000);
        System.out.println("**You look around the lab and notice many different machines**");
        Thread.sleep(2000);
        System.out.println("The team has prepared three stations for you");
        Thread.sleep(2000);
        System.out.println("Station one grinds your plants into a fine powder");
        Thread.sleep(2000);
        System.out.println("Station two disolves the plant powder in chemicals to extract the active ingredient");
        Thread.sleep(2000);
        System.out.println("Station three refines the mixure into a vaccine and seals it in a vile");
        System.out.print("\n");
        Thread.sleep(2000);

    }

    public static void labMenu() throws InterruptedException{

        System.out.println("1: Station One: Grinding");
        System.out.println("2: Station Two: Extracting");
        System.out.println("3: Station Three: Refine and package");
        System.out.println("Which station do you go to?");
        System.out.print("\n");
        System.out.print("Enter a station number 1, 2, or 3: ");


    }

    public static void stationAlreadyCompleted() throws InterruptedException{

        System.out.print("\n");
        System.out.println("You have already completed this station.");
        Thread.sleep(2000);
        System.out.println("Move on to the next step in the process.");
        System.out.print("\n");
        Thread.sleep(2000);

    }

    public static void completePreviousStation() throws InterruptedException{

        System.out.print("\n");
        System.out.println("Your materials are not ready for this step!");
        Thread.sleep(2000);
        System.out.println("Complete the previous station before moving on.");
        System.out.print("\n");
        Thread.sleep(2000);

    }

    public static void enterStation1() throws InterruptedException{

        System.out.println("Welcome to the Grinding Station");
        Thread.sleep(2000);
        System.out.println("You will have to take your plants and use this machine to make a fine powder.");
        System.out.print("\n");
        Thread.sleep(2000);
        System.out.println("**You see a dial with 3 unlabeled modes**");
        System.out.print("\n");
        Thread.sleep(2000);
        System.out.println("Oops, looks like the label wore off.");
        Thread.sleep(2000);
        System.out.println("You will have to guess which mode is the fine setting.");
        Thread.sleep(2000);
        System.out.println("Don't worry, the machine can't grind it too fine.");
        Thread.sleep(2000);
        System.out.println("But if it isn't ground fine enough you will have to try again.");
        System.out.print("\n");
        Thread.sleep(2000);

    }

    public static void grindingStation1(int modeSelect) throws InterruptedException{

        System.out.println("**You place the plant material into the grinder**");
        Thread.sleep(2000);
        System.out.println("**You turn the dial to mode " + modeSelect + " and press START**");
        Thread.sleep(2000);
        System.out.println("**The grinder roars to life as the blades chop up the plants**");
        Thread.sleep(4000);
        System.out.println("**The grinder stops and you examine the plant material**");
        System.out.print("\n");
        Thread.sleep(2000);

    }

    public static void enterStation2() throws InterruptedException{

        System.out.print("\n");
        System.out.println("Welcome to the extraction station!");
        Thread.sleep(2000);
        System.out.println("You will take the plant powder you made at the grinder and disolve it in chemicals.");
        Thread.sleep(2000);
        System.out.println("You will have to pick the correct chemicals to add to extract the active ingredient.");
        Thread.sleep(2000);
        System.out.println("Careful not to get any burns!");
        Thread.sleep(2000);
        System.out.println("**You examine the shelf and see labeled containers**");
        Thread.sleep(2000);
        System.out.println("**Thankfully these labels have not worn off!**");
        Thread.sleep(2000);
        System.out.println("You will need to select the correct chemical from the shelf");
        System.out.print("\n");
        Thread.sleep(2000);

    }

    public static void displayChemicals() throws InterruptedException{

        System.out.println("1: Sodium Na");
        System.out.println("2: Iron Fe");
        System.out.println("3: Potassium K");
        System.out.println("4: Silicon Si");
        System.out.println("5: Chlorine Cl");
        System.out.println("6: Carbon C");
        System.out.print("\n");
        Thread.sleep(2000);


    }

    public static void rightChemicals() throws InterruptedException{

        System.out.println("Yes that is right! Iron Fe and Carbon C make steel!");
        Thread.sleep(2000);
        System.out.println("**You watch the chemical fizz as the plant powder enters the chamber**");
        Thread.sleep(2000);
        System.out.println("**A buzzing noise is heard and a small tube full of liquid pops out**");
        Thread.sleep(2000);
        System.out.println("**You take the tube in your hand**");
        System.out.print("\n");
        Thread.sleep(2000);
        System.out.println("Station 2 completed!");
        System.out.print("\n");
        Thread.sleep(2000);

    }

    public static void wrongChemicals() throws InterruptedException{

        System.out.println("Sorry that isnt right.");
        Thread.sleep(2000);
        System.out.println("Look at a Periodic Table and try again!");
        System.out.print("\n");
        Thread.sleep(2000);

    }

    public static void enterStation3() throws InterruptedException{

        System.out.println("Congrats on all your hard work!");
        Thread.sleep(2000);
        System.out.println("You have gone through all the lab stations successfully.");
        System.out.print("\n");
        Thread.sleep(2000);
        System.out.println("This is the packing station.");
        Thread.sleep(2000);
        System.out.println("Simply insert the tube of the vaccine here and we can get this properly stored.");
        System.out.print("Enter the number 1 to insert tube of vaccine: ");

    }

    public static void playTheLab() throws InterruptedException{
        TheLab.enterTheLab();
        System.out.print("\n");
        int leaveLab = 0;
        int stationSelect;
        int stationsCompleted = 0;

        //used for the minigame at station1
        int station1Guess;
        //station1Answer is a random number between 1 and 3
        int station1Answer = (Player.pickAbility() + 1);

        //the following runs while the player remains in the lab
        while (leaveLab != 1) {

            TheLab.labMenu();
            stationSelect = input.nextInt();

            //get a valid station selection from player
            while (stationSelect < 1 || stationSelect > 3) {
                System.out.print("\n");
                System.out.println("There is no station " + stationSelect);
                System.out.print("\n");
                Thread.sleep(1000);
                TheLab.labMenu();
                stationSelect = input.nextInt();

            }

            //if player attempts a station already completed
            if (stationsCompleted == stationSelect || stationsCompleted > stationSelect) {
                TheLab.stationAlreadyCompleted();
                stationSelect = 100;
            }

            //if player attempts a station before completing the previous one
            if ((stationsCompleted + 1) != stationSelect && stationSelect != 100) {
                TheLab.completePreviousStation();
                stationSelect = 100;
            }

            //after a correct Station selection, choose the correct activity
            if ((stationsCompleted + 1) == stationSelect) {

                //player enters Station 1
                if (stationSelect == 1) {

                    TheLab.enterStation1();
                    Boolean exitStation1 = true;
                    while(exitStation1) {
                        System.out.println("Which mode do you try?");
                        System.out.print("Enter a number 1, 2, or 3: ");
                        station1Guess = input.nextInt();
                        System.out.print("\n");

                        //verify input from user is in the correct range
                        while (station1Guess < 1 || station1Guess > 3) {

                            System.out.println("That mode does not exist on this machine.");
                            Thread.sleep(2000);
                            System.out.println("Which mode do you try?");
                            System.out.print("Enter a number 1, 2, or 3: ");
                            station1Guess = input.nextInt();
                            System.out.print("\n");
                        }

                        //if the player guesses wrong they must try again
                        if (station1Guess != station1Answer) {
                            TheLab.grindingStation1(station1Guess);
                            System.out.println("Hrmm, that is still too coarse.");
                            Thread.sleep(2000);
                            System.out.println("Try another setting, we need a fine powder.");
                            System.out.print("\n");
                        }

                        //if the player guesses right they can move on to the next station 2
                        if (station1Guess == station1Answer) {
                            TheLab.grindingStation1(station1Guess);
                            System.out.println("Perfect! A fine powder consistency.");
                            Thread.sleep(2000);
                            System.out.println("Now you can take the powder to the chemical station 2.");
                            stationsCompleted += 1;
                            exitStation1 = false;
                        }
                    }
                    System.out.println("Station 1 completed");
                    System.out.print("\n");
                    Thread.sleep(2000);

                }
                //player enters Station 2
                if (stationSelect == 2) {

                    TheLab.enterStation2();
                    Boolean exitStation2 = true;
                    int station2Answer1 = 2;
                    int station2Answer2 = 6;
                    int playerChemGuess1;
                    int playerChemGuess2;

                    while (exitStation2) {

                        System.out.println("Which of these two elements combine to form steel?");
                        System.out.println("Order matters!");
                        System.out.print("\n");
                        TheLab.displayChemicals();
                        System.out.print("Enter a number 1 - 6 for element 1: ");
                        playerChemGuess1 = input.nextInt();

                        while (playerChemGuess1 < 1 || playerChemGuess1 > 6) {

                            System.out.print("\n");
                            System.out.println("We dont have that.");
                            System.out.print("Enter a number 1 - 6 for element 1: ");
                            playerChemGuess1 = input.nextInt();

                        }

                        System.out.print("\n");
                        Thread.sleep(1000);
                        System.out.print("Enter a number 1 - 6 for element 2: ");
                        playerChemGuess2 = input.nextInt();

                        while (playerChemGuess2 < 1 || playerChemGuess2 > 6) {

                            System.out.print("\n");
                            System.out.println("We dont have that.");
                            System.out.print("Enter a number 1 - 6 for element 2: ");
                            playerChemGuess2 = input.nextInt();

                        }

                        System.out.print("\n");
                        Thread.sleep(2000);

                        if (playerChemGuess1 == station2Answer1 && playerChemGuess2 == station2Answer2) {

                            TheLab.rightChemicals();
                            stationsCompleted += 1;
                            exitStation2 = false;
                        }else {

                            TheLab.wrongChemicals();
                        }
                    }
                }

                //player enters Station 3
                if (stationSelect == 3) {

                    int handOverTube;
                    TheLab.enterStation3();
                    handOverTube = input.nextInt();

                    while (handOverTube != 1) {

                        Thread.sleep(2000);
                        System.out.print("\n");
                        Thread.sleep(2000);
                        System.out.println("**You stare at the machine**");
                        Thread.sleep(2000);
                        System.out.println("**You are enamored by the sight of its magnificence**");
                        Thread.sleep(3000);
                        System.out.print("Hey.. uhhh ");
                        Thread.sleep(1000);
                        System.out.println("are you going to stand there all day?");
                        Thread.sleep(2000);
                        System.out.println("PUT THE TUBE IN THE MACHINEEEEE ALREADY");
                        Thread.sleep(1000);

                        handOverTube = input.nextInt();

                    }

                    stationsCompleted += 1;
                    System.out.print("\n");
                    Thread.sleep(2000);
                    //the player leaves the lab
                    leaveLab = 1;
                }

            }

        }

    }

}






