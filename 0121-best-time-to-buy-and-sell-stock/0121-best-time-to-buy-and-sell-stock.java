class Solution{
    public int maxProfit(int[] price){
        int maxprofit =0;
        int minprice=price[0];
       for(int i=1;i<price.length;i++){
        int profit = price[i]- minprice;
         maxprofit = Math.max(maxprofit, profit);
        minprice= Math.min(minprice, price[i]);
       }
       return maxprofit;
    }
}