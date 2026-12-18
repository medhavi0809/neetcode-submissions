class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer,Integer> op=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(op.containsKey(nums[i])){
                if(Math.abs(op.get(nums[i])-i)<=k){
                    return true;
                }

            }
            op.put(nums[i],i);
        }
        return false;
    }
}
//1. hashmap index and element store
//2. par agr vo element milgya tb uska abs diff <k true nai toh update krdenge 
