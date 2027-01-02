class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int left = 0;
        int right = limit;
        int[] pending = new int[limit+1];
        int boats = 0;

        for(int p: people){
            pending[p]++;
        }

        while(left<=right){
            while (left <= right && pending[left] == 0) left++;
            while (right >= left && pending[right] == 0) right--;

            if(left > right) break;
            pending[right]--;
            boats++;
            if(left+right <= limit && pending[left] > 0){
                pending[left]--;
            }
        }

        return boats;
    }
}