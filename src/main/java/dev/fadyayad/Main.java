package dev.fadyayad;

import org.junit.Assert;

public class Main {
    public static int maxProfit(int[] prices) {
        int maxProfit = 0;
        int l=0;
        int profit = 0;
        for(int i=0; i<prices.length; i++){
            profit = prices[i] - prices[l];
            if(profit < 0){
                l = i;
                continue;
            }

            maxProfit = Math.max(maxProfit, profit);
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        Assert.assertEquals(5, maxProfit(new int[]{7,1,5,3,6,4}));
        Assert.assertEquals(0, maxProfit(new int[]{7,6,4,3,1}));
    }
}