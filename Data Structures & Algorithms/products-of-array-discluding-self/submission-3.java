class Solution {
    public int[] productExceptSelf(int[] nums) {
        var sum = 1;
        var zeros = new HashSet<Integer>();

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                sum = sum * nums[i];
            } else {
                zeros.add(i);
            }
        }
        for (int i = 0; i < nums.length; i++) {
            if (zeros.size() > 1 || (zeros.size() == 1 && nums[i] != 0)) {
                nums[i] = 0;
            } else if (nums[i] == 0) {
                nums[i] = sum;
            } else {
                nums[i] = sum / nums[i];
            }
        }

        return nums;
    }
}
