class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> fox= new HashSet<>();
        for(int i=0; i<nums.length;i++){
            if(fox.add(nums[i])==false){
                return true;
            }
        }
        return false;
    }
}