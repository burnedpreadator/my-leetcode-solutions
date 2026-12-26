class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        int[] dp = new int[n+1];
        dp[n]=1;

        for(int i=n-1; i>=0 ;i--){
            char first = s.charAt(i);

            if(first == '0'){
                dp[i] = 0;
                continue;
            }

            int ways = dp[i+1];
            //220
            if(i+1 < n){
                char second = s.charAt(i+1);
                boolean isTenToNineteen = (first == '1' && second >='0' && second<='9');
                boolean isTwentyToTwentySix = (first == '2' && second >='0' && second<='6');

                if(isTenToNineteen || isTwentyToTwentySix){
                    ways += dp[i+2];
                }
            }
            dp[i] = ways;
        }
        return dp[0];
    }
}