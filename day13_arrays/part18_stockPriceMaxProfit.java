import java.util.*;

public class part18_stockPriceMaxProfit {
    public static int buyAndSellStocks(int prices[]){
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        // extra part
        int buyDay = 0;
        int sellDay = 0;

        for(int i=0; i<prices.length; i++){
            if (buyPrice < prices[i]) {
                int profit = prices[i] - buyPrice;
                // maxProfit = Math.max(maxProfit, profit);
                if (maxProfit < profit) {
                    maxProfit = profit;
                    sellDay = i+1;      //extra prt
                }
            }
            else{  //buyPrice is smaller--> buy instead of selling!!
                buyPrice = prices[i];
                buyDay = i+1;   //extra prt
            }
        }
        // extra prt
        System.out.println("buy on day :"+buyDay);
        System.out.println("sell on day :"+sellDay);
        // extra prt abv one
        return maxProfit;
    }
    public static void main(String[] args){
        int prices[] = {7, 1, 5, 3, 6, 4};
        System.out.println("Maxmum Profit that can be Achieved: "+buyAndSellStocks(prices));
    }
}
