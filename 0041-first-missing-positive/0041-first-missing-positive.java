class Solution {
    public int firstMissingPositive(int[] nums) {
        int i = 0;
        while(i < nums.length){
            if(i+1 == nums[i] || nums[i] > nums.length || nums[i] <= 0) i++;
            else {
                int idx = nums[i] - 1;
                if(nums[idx] == nums[i]) i++;
                else {
                    int temp = nums[idx];
                    nums[idx] = nums[i];
                    nums[i] = temp;
                }
            }
        }
        for(int j = 0; j < nums.length; j++){
            if(j + 1 != nums[j]){
                return j+1;
            }
        }
        return nums.length + 1;
    }
}