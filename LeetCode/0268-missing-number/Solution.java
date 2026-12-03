class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        boolean[] present = new boolean[nums.length+1];
        for(int i=0; i<n; i++){
            int val = nums[i];
            present[val] = true;
        }

        for(int i=0; i<present.length; i++){
            if(present[i]== false){
                return i;
            }
        }
        return n;
    }
}