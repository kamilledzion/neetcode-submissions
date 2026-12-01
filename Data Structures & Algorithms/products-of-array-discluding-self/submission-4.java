class Solution {
    public int[] productExceptSelf(int[] nums) {
        var fromStart = new int[nums.length];
        var fromEnd = new int[nums.length];

        fromStart[0] = 1;
        fromEnd[nums.length-1] = 1;

        for (int i = 1; i < nums.length; i++) {
            fromStart[i] = fromStart[i - 1] * nums[i - 1];
            fromEnd[nums.length - 1 - i] = fromEnd[nums.length - i] * nums[nums.length - i];
        }

        for (int i = 0; i < nums.length; i++) {
            nums[i] = fromStart[i] * fromEnd[i];
        }

        return nums;
    }
}  
