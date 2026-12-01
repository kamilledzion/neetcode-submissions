class Solution {
    public int[] productExceptSelf(int[] nums) {
        var sum = 1;
        var zeros = new HashSet<Integer>();
        var result = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                sum = sum * nums[i];
            } else {
                zeros.add(i);
            }
        }
        for (int i = 0; i < nums.length; i++) {
            if (zeros.size() > 1 || (zeros.size() == 1 && nums[i] != 0)) {
                result[i] = 0;
            } else if (nums[i] == 0) {
                result[i] = sum;
            } else {
                result[i] = sum / nums[i];
            }
        }

        return result;
    }
}
