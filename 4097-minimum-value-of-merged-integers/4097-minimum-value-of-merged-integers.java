class Solution {
    public int minMergedInteger(int[] nums) {
        int minMergedValue = Integer.MAX_VALUE;
        for(int i = 0;i<nums.length;i+=2){
            String mergedString = String.valueOf(nums[i])+String.valueOf(nums[i+1]);
            int mergedValue = Integer.parseInt(mergedString);
            minMergedValue = Math.min(minMergedValue,mergedValue);
        }
        return minMergedValue;
    }
}