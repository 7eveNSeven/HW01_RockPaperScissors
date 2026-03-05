import java.util.Scanner;

public class RockPaperScissors {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Player A, enter your move (R, P, or S): ");
        String playerA = scanner.nextLine();

        System.out.print("Player B, enter your move (R, P, or S): ");
        String playerB = scanner.nextLine();

        scanner.close();

        determineWinner(playerA, playerB);
    }

    public static void determineWinner(String playerA, String playerB) {
        String a = playerA.toUpperCase();
        String b = playerB.toUpperCase();

        // Tie check
        if (a.equals(b)) {
            String fullName = getFullName(a);
            System.out.println(fullName + " vs " + fullName + " it's a Tie!");
            return;
        }

        // Determine winner
        if (a.equals("R") && b.equals("S")) {
            System.out.println("Rock breaks Scissors");
            System.out.println("Player A wins!");
        } else if (a.equals("S") && b.equals("R")) {
            System.out.println("Rock breaks Scissors");
            System.out.println("Player B wins!");
        } else if (a.equals("P") && b.equals("R")) {
            System.out.println("Paper covers Rock");
            System.out.println("Player A wins!");
        } else if (a.equals("R") && b.equals("P")) {
            System.out.println("Paper covers Rock");
            System.out.println("Player B wins!");
        } else if (a.equals("S") && b.equals("P")) {
            System.out.println("Scissors cuts Paper");
            System.out.println("Player A wins!");
        } else if (a.equals("P") && b.equals("S")) {
            System.out.println("Scissors cuts Paper");
            System.out.println("Player B wins!");
        }
    }

    public static String getFullName(String move) {
        if (move.equals("R")) {
            return "Rock";
        } else if (move.equals("P")) {
            return "Paper";
        } else {
            return "Scissors";
        }
    }
}