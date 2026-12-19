class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> n = new HashSet<>();
        for(int i:nums){
            if(!n.add(i))
            return true;
        }
        return false;
    }
}