import java.util.*;

public class GamblingSimulator {

    static final int STAKE = 100;
    static final int BET = 1;
    static final int DAYS = 20;

    // UC1: Initial Stake
    public static int getInitialStake() {
        return STAKE;
    }

    // UC2: Win or Lose
    public static int placeBet() {
        return (int)(Math.random() * 2); // 0 = lose, 1 = win
    }

    // UC3: Play for a day until 50% win/loss
    public static int playGame() {
        int stake = getInitialStake();

        while (stake > 50 && stake < 150) {
            int result = placeBet();
            if (result == 1)
                stake += BET;
            else
                stake -= BET;
        }

        return stake;
    }

    // UC4, UC5, UC6, UC7 combined monthly simulation
    public static void simulateMonth() {

        int totalMoney = 0;
        int winDays = 0;
        int lossDays = 0;

        int maxWin = Integer.MIN_VALUE;
        int maxLoss = Integer.MAX_VALUE;

        int luckyDay = 0;
        int unluckyDay = 0;

        for (int day = 1; day <= DAYS; day++) {

            int finalStake = playGame();
            int profit = finalStake - STAKE;

            totalMoney += profit;

            // UC5: Count win/loss days
            if (profit > 0)
                winDays++;
            else
                lossDays++;

            // UC6: Track lucky/unlucky day
            if (profit > maxWin) {
                maxWin = profit;
                luckyDay = day;
            }

            if (profit < maxLoss) {
                maxLoss = profit;
                unluckyDay = day;
            }
        }

        // UC4 Output
        System.out.println("Total Money after 20 days: " + totalMoney);

        // UC5 Output
        System.out.println("Winning Days: " + winDays);
        System.out.println("Losing Days: " + lossDays);

        // UC6 Output
        System.out.println("Luckiest Day: Day " + luckyDay + " Profit: " + maxWin);
        System.out.println("Unluckiest Day: Day " + unluckyDay + " Loss: " + maxLoss);

        // UC7 Decision
        if (totalMoney > 0)
            System.out.println("Continue Gambling Next Month");
        else
            System.out.println("Stop Gambling");
    }

    public static void main(String[] args) {
        simulateMonth();
    }
}