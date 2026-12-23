class Solution {
    public int findDuplicate(int[] nums) {
        int i = 0;
        int lastSwapped = -1;
        while (i < nums.length) {
            if (i + 1 == nums[i])
                i++;
            else {
                if (lastSwapped == nums[i])
                    return nums[i];
                else {
                    lastSwapped = nums[i];
                    int idx = nums[i] - 1;
                    int temp = nums[idx];
                    nums[idx] = nums[i];
                    nums[i] = temp;
                }
            }
        }
        return -1;
    }
}