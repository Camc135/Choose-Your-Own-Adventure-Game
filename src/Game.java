import java.util.Scanner;

public class Game {
    static void main() {
        boolean gameRunning = true;
        String startMessage = "You are walking through an enchanted forest at sunset. You come to a crossroads. Do you (1) go right and follow a path along a river, or (2) go left and follow a path up a mountain?";
        Scanner scanner = new Scanner(System.in);
        // User response for beginning question
        String response;
        // Decision about user restarting or ending game
        String decision;
        while (gameRunning) {
            System.out.println(startMessage);
            response = scanner.nextLine();
            while (!response.equals("1") && !response.equals("2")) {
                System.out.println("Choose 1 or 2");
                response = scanner.nextLine();
            }
            if (response.equals("1")) {
                System.out.println("After walking for a while, you come across a rickety bridge crossing the river. Do you (1) cross the bridge, or (2) continue following the path? ");
                // User response to Option 1 in Paths pdf
                String responsea1 = scanner.nextLine();
                while (!responsea1.equals("1") && !responsea1.equals("2")) {
                    System.out.println("Choose 1 or 2");
                    responsea1 = scanner.nextLine();
                }
                if (responsea1.equals("1")) {
                    System.out.println("The bridge cannot support human weight. You get swept away in the river. Game Over.");
                } else {
                    System.out.println("You follow the path leading to an abandoned castle. You explore the castle, finding many riches. Game Over.");
                }
            } else {
                System.out.println("As you climb up the mountain, you come across a cave. Inside the cave, you can hear a faint snoring, but there is also a fire inside the cave. Do you (1) explore the cave or (2) continue climbing up the mountain?");
                // User response to Option 2 in Paths pdf
                String responseb1 = scanner.nextLine();
                while (!responseb1.equals("1") && !responseb1.equals("2")) {
                    System.out.println("Choose 1 or 2");
                    responseb1 = scanner.nextLine();
                }

                if (responseb1.equals("1")) {
                    System.out.println("Inside the cave, you find a sleeping dragon guarding its piles of treasure. Do you (1) sneak past the dragon to warm up by the fire or (2) leave the cave?");
                    //User response to Option 2.1 in Paths pdf
                    String responseb2 = scanner.nextLine();
                    while (!responseb2.equals("1") && !responseb2.equals("2")) {
                        System.out.println("Choose 1 or 2");
                        responseb2 = scanner.nextLine();
                    }
                    if (responseb2.equals("1")) {
                        System.out.println("The dragon wakes up but is kind, and allows you to warm yourself by the fire and take a small portion of its treasure in exchange for leaving the mountain. You choose to leave the mountain with the riches. Game Over.");
                    } else {
                        System.out.println("You happen upon a cliff while climbing the mountain. You are now stranded. Game Over.");
                    }
                } else {
                    System.out.println("You happen upon a cliff while climbing the mountain. You are now stranded. Game Over.");
                }
            }
            // Additional choice after Game Over to restart or end
            System.out.println("Press 1 to restart, press 2 to end");
            decision = scanner.nextLine();
            while (!decision.equals("1") && !decision.equals("2")) {
                System.out.println("Choose 1 or 2");
                decision = scanner.nextLine();
            }
            if (decision.equals("1")) {
                continue;
            } else {
                System.out.println("Game Exited");
                gameRunning = false;
                scanner.close();
            }
        }
    }
}