class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int[] x = new int[nums.length];
        for(int i = 0; i < nums.length; i++){
            x[i] = i+1;
        }
        for(int i = 0; i < nums.length; i++){
            x[nums[i]-1] = 0;
        }
        for(int i = 0; i < nums.length; i++){
            if(x[i] != 0) ans.add(x[i]);
        }
        return ans;
    }
}