package Adventure;

import java.util.Scanner;
//Isaac Class
//this class is the exploration portion of the game which allows the user to go
//within a location in an area and also experience secret events
public class Exploration {


    public void JungleExploration() {
        System.out.println("\n--- Welcome to the heart of the Amazon Jungle ---");
        System.out.println("The air is thick with humidity. Vines dangle from towering trees, and unseen creatures stir in the shadows.");
        System.out.println("As you push forward, your path is blocked by a tangle of thick vines.");
        System.out.println("What will you do next?");


        System.out.println("\nYou step out of the vine-filled area and continue deeper into the jungle...");
        System.out.println("The trees part, and you find yourself in a small, serene grassy field.");

        // Random encounter outcome
        int outcome = (int) (Math.random() * 3);
        switch (outcome) {
            case 0:
                System.out.println("Suddenly, an infected wolf leaps from the bushes! It snarls and bites you.");
                System.out.println("You manage to fend it off with your knife, but not without injury.");
                // Reduce health or add other effects

                break;
            case 1:
                System.out.println("You spot a rare flower glowing in the distance.");
                System.out.println("This is one of the ingredients for the cure! You carefully pluck it and store it.");

                break;
            case 2:
                System.out.println("The quiet surroundings seem peaceful for now. You take a moment to rest and recover.");

                break;
        }
    }

}

