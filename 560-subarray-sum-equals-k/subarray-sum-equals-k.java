class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer>mp = new HashMap<>();
        
        mp.put(0, 1);

        int currSum = 0;
        int count = 0;

        for(int i = 0; i<nums.length; i++){
            currSum += nums[i];
            int target = currSum - k;
            if(mp.containsKey(target)){
                count += mp.get(target);
            }

            mp.put(currSum, mp.getOrDefault(currSum, 0)+1);
        }

        return count;
    }
}