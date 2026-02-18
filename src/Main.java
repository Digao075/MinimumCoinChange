import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static int calculateMinChange(int amount, List<Integer> coins) {
        if (coins == null || coins.isEmpty()) {
            return -1;
        }
        return computeMinChange(amount, coins, new HashMap<>());
    }

    private static int computeMinChange(int amount, List<Integer> coins, Map<Integer, Integer> memo) {
        if (amount == 0) {
            return 0;
        }
        if (amount < 0) {
            return -1;
        }
        if (memo.containsKey(amount)) {
            return memo.get(amount);
        }

        int minCoins = -1;

        for (var coin : coins) {
            int remainder = amount - coin;
            int result = computeMinChange(remainder, coins, memo);

            if (result != -1) {
                int coinsCount = result + 1;
                if (minCoins == -1 || coinsCount < minCoins) {
                    minCoins = coinsCount;
                }
            }
        }

        memo.put(amount, minCoins);
        return minCoins;
    }

    public static void main(String[] args) {
        var coins1 = List.of(1, 2, 5);
        int amount1 = 11;
        System.out.println("Coins for " + amount1 + ": " + calculateMinChange(amount1, coins1));

        var coins2 = List.of(2);
        int amount2 = 3;
        System.out.println("Coins for " + amount2 + ": " + calculateMinChange(amount2, coins2));

        System.out.println("Coins for 0: " + calculateMinChange(0, coins1));
    }
}