class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int totalSum = 0;
        for(int num : nums){
            totalSum+=num;
        }
        if(Math.abs(target)>totalSum || (target+totalSum)%2 != 0){
            return 0;
        }
        int subset = (totalSum+target)/2;
        int[] dp = new int[subset+1];
        dp[0] = 1;

        for (int num: nums){
            for(int s=subset; s>=num; s--){
                dp[s] += dp[s-num];
            }
        }

        return dp[subset];
    }
}