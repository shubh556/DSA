class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int i = 0;
        while(i < nums.length){
            if(i+1 == nums[i]) i++;
            else {
                int idx = nums[i] - 1;
                if(nums[idx] == nums[i]) {
                    i++;
                }
                else{
                    int temp = nums[idx];
                    nums[idx] = nums[i];
                    nums[i] = temp;
                }
            }
        }
        for(int j = 0; j < nums.length; j++){
            if(j+1 != nums[j]) ans.add(j+1);
        }
        return ans;
    }
}