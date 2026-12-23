public class buyandsellstock {
    public static void main(String[] args) {
        int[] prices = { 10,50,10,20,50,4};
        int buy = prices[0];
        int ans = 0;
        for (int i = 1; i <prices.length ; i++) {
            int profit = prices[i] - buy;
            ans = Math.max(ans,profit);
            if(prices[i]< buy && i != prices.length-1){
                buy = prices[i];
            }
        }
        int sold = buy + ans;
        System.out.println("Profit: "+ans);
        System.out.println("Bought at: " + buy + ", Sold at: " + sold);
    }
}
