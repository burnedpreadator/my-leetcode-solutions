class Solution {

    public int count=0;
    public int findTargetSumWays(int[] nums, int target) {
        recursion(nums, 0, target, 0);
        return count;
    }

    public void recursion(int[] nums, int index, int target, int total){
        if(index == nums.length){
            if(target == total){
                count++;
            }
            return;
        }
        recursion(nums, index+1, target, total + nums[index]);
        recursion(nums, index+1, target, total - nums[index]);
    }
}