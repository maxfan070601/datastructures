import java.util.Random;

public class Monopoly {
    static final int BOARD_SIZE = 40;
    static final int JAIL = 10;
    static final int GO_TO_JAIL = 30;
    static final int SIMULATIONS = 1000;
    static final int MOVES = 120;
    static final int[] CHANCE_SPACES = {7, 22, 36};
    static final int[] COMMUNITY_CHEST_SPACES = {2, 17, 33};
    
    static int[] landingCounts = new int[BOARD_SIZE];
    static int[] finalCounts = new int[BOARD_SIZE];
    static Random rand = new Random();

    public static void main(String[] args) {
        for (int j = 0; j < SIMULATIONS; j++) {
            int position = 0;
            boolean inJail = false;
            
            for (int i = 0; i < MOVES; i++) {
                int doublesCount = 0;
                int finalPosition = position;

                if (inJail) {
                    boolean rolledOut = false;
                    for (int k = 0; k < 3; k++) {
                        int dice1 = rollDie();
                        int dice2 = rollDie();
                        if (dice1 == dice2 || k == 2) {
                            rolledOut = true;
                            position = (position + dice1 + dice2) % BOARD_SIZE;
                            landingCounts[position]++;
                            break;
                        }
                    }
                    if (!rolledOut) {
                        finalCounts[JAIL]++;
                        continue;
                    }
                }

                while (true) {
                    int dice1 = rollDie();
                    int dice2 = rollDie();
                    boolean isDouble = (dice1 == dice2);

                    if (isDouble) doublesCount++;
                    else doublesCount = 0;

                    if (doublesCount == 3) {
                        finalPosition = JAIL;
                        inJail = true;
                        landingCounts[JAIL]++;
                        break;
                    }

                    position = (position + dice1 + dice2) % BOARD_SIZE;
                    landingCounts[position]++;

                    if (position == GO_TO_JAIL) {
                        finalPosition = JAIL;
                        inJail = true;
                        landingCounts[JAIL]++;
                        break;
                    }

                    if (isChanceSpace(position)) {
                        position = drawChanceCard(position);
                        landingCounts[position]++;
                    }
                    
                    if (isCommunityChestSpace(position)) {
                        position = drawCommunityChestCard(position);
                        landingCounts[position]++;
                    }
                    
                    finalPosition = position;
                    if (!isDouble) break;
                }
                
                finalCounts[finalPosition]++;
                position = finalPosition;
            }
        }
        printAverageProbabilities("Landing Probability", landingCounts);
        printAverageProbabilities("Final Position Probability", finalCounts);
    }

    static int rollDie() {
        return rand.nextInt(6) + 1;
    }

    static boolean isChanceSpace(int position) {
        for (int space : CHANCE_SPACES) {
            if (position == space) return true;
        }
        return false;
    }
    
    static boolean isCommunityChestSpace(int position) {
        for (int space : COMMUNITY_CHEST_SPACES) {
            if (position == space) return true;
        }
        return false;
    }
    
    static int drawChanceCard(int position) {
        int card = rand.nextInt(16);
        switch (card) {
            case 0: return 39; // Boardwalk
            case 1: return 0; // Go
            case 2: return 24; // Illinois Avenue
            case 3: return 11; // St. Charles Place
            case 4: case 5: return (position < 5 || position >= 35) ? 5 : (position < 15 ? 15 : (position < 25 ? 25 : 35)); // Nearest Railroad
            case 6: return (position < 12 || position >= 28) ? 12 : 28; // Nearest Utility
            case 10: return Math.max(position - 3, 0); // Go back 3 spaces
            case 11: return JAIL; // Go to Jail
            case 14: return 5; // Reading Railroad
            default: return position; // Non-movement cards
        }
    }
    
    static int drawCommunityChestCard(int position) {
        int card = rand.nextInt(16);
        switch (card) {
            case 0: return 0; // Advance to Go
            case 5: return JAIL; // Go to Jail
            default: return position; // Non-movement cards
        }
    }

    static void printAverageProbabilities(String label, int[] counts) {
        int totalLandings = 0;
        for (int count : counts) {
            totalLandings += count;
        }

        System.out.println("\n" + label + ":");
        for (int i = 0; i < BOARD_SIZE; i++) {
            double probability = (counts[i] / (double) (SIMULATIONS * MOVES)) * 100;
            System.out.printf("Square %2d: %.6f%%\n", i, probability);
        }
    }
}
