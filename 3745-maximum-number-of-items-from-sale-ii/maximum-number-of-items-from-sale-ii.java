import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int[] freq = new int[n + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        int[] divisibleCount = new int[n + 1];

        for (int factor = 1; factor <= n; factor++) {
            for (int multiple = factor; multiple <= n; multiple += factor) {
                divisibleCount[factor] += freq[multiple];
            }
        }

        for (int[] itm : items) {
            int factor = itm[0];
            itm[0] = divisibleCount[factor] - 1;
        }

        Arrays.sort(items, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        int minPrice = items[0][1];

        long remainingBudget = budget;
        long answer = 0;

        for (int[] item : items) {

            int freeCount = item[0];
            int price = item[1];

            if (price > 2L * minPrice) {
                break;
            }

            if (freeCount <= 0) {
                continue;
            }

            long quantity = Math.min(freeCount, remainingBudget / price);

            answer += quantity * 2;
            remainingBudget -= quantity * price;
        }

        answer += remainingBudget / minPrice;

        return (int) answer;
    }
}