class Solution {
    public String reorganizeString(String s) {
        int n = s.length();
        int[] freqMap = new int[26];

        int maxFreq = 0;
        int maxChar = 0;

        for(char c:s.toCharArray()){
            int i= c - 'a';
            freqMap[i]++;
            if(freqMap[i] > maxFreq){
                maxFreq = freqMap[i];
                maxChar = i;
            }
        }

        if(maxFreq > (n+1)/2){
            return "";
        }

        char[] result = new char[n];
        int idx = 0;
        while(freqMap[maxChar]>0){
            result[idx] = (char) ('a' + maxChar);
            idx+=2;
            freqMap[maxChar]--;
        }

        for(int i=0; i<26; i++){
            while(freqMap[i]>0){
                if(idx >= n){
                    idx = 1;
                }
                result[idx] = (char) ('a' + i);
                idx+=2;
                freqMap[i]--;
            }
        }

        return new String(result);
    }
}