class Solution {
    public int change(int amount, int[] coins) {
        int[][] dp = new int[coins.length][amount + 1];
        for(int i = 0;i<coins.length;i++){
            dp[i][0] = 1;
        }
        for(int a = 0;a<=amount;a++){
            if(a % coins[0] == 0){
                dp[0][a] = 1;
            }
        }
        for(int i = 1;i<coins.length;i++){
            for(int j = 1;j<=amount;j++){
                int notTake = dp[i-1][j];
                int take = 0;
                if(j >= coins[i]){
                    take = dp[i][j - coins[i]];
                }
                dp[i][j] = take + notTake;
            }
        }
        return dp[coins.length-1][amount];
    }
}